package me.tr.jgot.beans.components.type;

import me.tr.jgot.utility.Logger;

import java.lang.reflect.*;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ArgumentsResolver {

    private ArgumentsResolver() {
    }

    private static final ThreadLocal<Set<Type>> VISITED_TYPES = ThreadLocal.withInitial(HashSet::new);

    public static GenericTypeArgument<?>[] resolve(Type type) {
        return switch (type) {
            case ParameterizedType pt -> {
                Logger.debug("Extracting parameters from a ParameterizedType.");
                yield Arrays.stream(pt.getActualTypeArguments())
                        .map(ArgumentsResolver::resolveArg)
                        .toArray(GenericTypeArgument[]::new);
            }
            case Class<?> cls when cls.isArray() ->
                    new GenericTypeArgument[]{new GenericTypeArgument<>(cls.getComponentType(), new GenericTypeArgument[0])};
            case GenericArrayType gat -> {
                Logger.debug("Extracting parameters from a GenericArrayType.");
                yield new GenericTypeArgument[]{resolveArg(gat.getGenericComponentType())};
            }
            case TypeVariable<?> tv -> {
                if (!VISITED_TYPES.get().add(tv)) {
                    Logger.debug("Circular reference detected for TypeVariable: " + tv.getName() + ". Breaking recursion.");
                    yield new GenericTypeArgument[0];
                }
                try {
                    Logger.debug("Extracting bounds from a TypeVariable.");
                    Type[] bounds = tv.getBounds();
                    yield Arrays.stream(bounds)
                            .map(ArgumentsResolver::resolveArg)
                            .toArray(GenericTypeArgument[]::new);
                } finally {
                    VISITED_TYPES.get().remove(tv);
                }
            }
            case WildcardType wt -> {
                Logger.debug("Extracting bounds from a WildcardType.");
                WildcardTypeBound[] bounds = getTypes(wt);
                yield Arrays.stream(bounds).map(bound -> {
                    GenericTypeArgument<?>[] arguments = resolve(bound.type());
                    return new GenericWildcardArgument<>(bound.type(), arguments, bound.upper());
                }).toArray(GenericTypeArgument[]::new);
            }
            case null, default -> new GenericTypeArgument[0];
        };
    }

    private static GenericTypeArgument<?> resolveArg(Type argType) {
        GenericTypeArgument<?>[] argsOfArg = resolve(argType);
        return new GenericTypeArgument<>(argType, argsOfArg);
    }

    private static WildcardTypeBound[] getTypes(WildcardType wt) {
        WildcardTypeBound[] upper = Arrays.stream(wt.getUpperBounds())
                .map(bound -> new WildcardTypeBound(bound, true))
                .toArray(WildcardTypeBound[]::new);
        WildcardTypeBound[] lower = Arrays.stream(wt.getLowerBounds())
                .map(bound -> new WildcardTypeBound(bound, false))
                .toArray(WildcardTypeBound[]::new);

        WildcardTypeBound[] result = new WildcardTypeBound[upper.length + lower.length];

        System.arraycopy(upper, 0, result, 0, upper.length);
        System.arraycopy(lower, 0, result, upper.length, lower.length);

        return result;
    }

    private record WildcardTypeBound(Type type, boolean upper) {
    }
}
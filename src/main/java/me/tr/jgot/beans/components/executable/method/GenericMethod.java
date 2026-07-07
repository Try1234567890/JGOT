package me.tr.jgot.beans.components.executable.method;

import me.tr.jgot.beans.components.executable.ExecutableInvoker;
import me.tr.jgot.beans.components.executable.GenericExecutable;
import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.utility.Logger;

import java.lang.reflect.Executable;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Optional;
import java.util.function.Function;

public class GenericMethod extends GenericExecutable {

    protected GenericMethod(Object instance, Executable rawExecutable, GenericType<?> type,
                            Function<GenericExecutable, ? extends ExecutableInvoker> invoker) {
        super(instance, rawExecutable, type, invoker);
    }

    protected GenericMethod(Object instance, Executable rawExecutable,
                            GenericType<?> returnType) {
        super(instance, rawExecutable, returnType, getInvoker(instance));
    }

    protected GenericMethod(Object instance,
                            Method rawExecutable) {
        super(instance, rawExecutable, GenericType.of(rawExecutable.getGenericReturnType()), getInvoker(instance));
    }

    public static GenericMethod ofStatic(Method method) {
        return new GenericMethod(null, method);
    }

    public static GenericMethod ofInstance(Object instance, Method method) {
        return new GenericMethod(instance, method);
    }

    @Override
    protected Method getRawExecutable() {
        return (Method) super.getRawExecutable();
    }

    private static Function<GenericExecutable, MethodInvoker> getInvoker(Object instance) {
        return (ex) ->
                instance == null
                        ? MethodInvoker.ofStatic((GenericMethod) ex)
                        : MethodInvoker.ofInstance(instance, (GenericMethod) ex);
    }

    /**
     * Checks if the {@code rawMethod} can be used to instantiate {@code cls}.
     * <p>
     * The method returns an {@link Optional} of the {@link TypedMethod} instance
     * if is considered an instancing method for the {@code cls}, otherwise returns an {@link Optional#empty()}.
     *
     * @param rawMethod The method to check.
     * @param cls The class that should instance.
     * @return An optional object of the {@link TypedMethod} object of the {@code rawMethod}.
     * @param <T> The class type to instance, or in other words, the return object type of the method.
     */
    public static <T> Optional<TypedMethod<T>> canBeAnInstanceMethod(Method rawMethod, Class<T> cls) {
        if (!Modifier.isStatic(rawMethod.getModifiers())) {
            Logger.debug("The method " + rawMethod + " is not static. Cannot be used to instantiate " + cls);
            return Optional.empty();
        }

        TypedMethod<T> method = TypedMethod.ofTypedStatic(rawMethod);
        GenericType<T> returnType = method.getType();

        if (returnType.is(Class.class) || !returnType.isAssignableFrom(cls)) {
            Logger.debug("The method " + rawMethod + " doesn't returns an instance of " + cls);
            return Optional.empty();
        }

        return Optional.of(method);
    }
}














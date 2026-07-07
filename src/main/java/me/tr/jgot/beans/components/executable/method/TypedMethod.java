package me.tr.jgot.beans.components.executable.method;

import me.tr.jgot.beans.components.executable.GenericExecutable;
import me.tr.jgot.beans.components.type.GenericType;

import java.lang.reflect.Method;
import java.util.function.Function;

@SuppressWarnings("unchecked")
public class TypedMethod<T> extends GenericMethod {

    protected TypedMethod(Object instance,
                          Method rawExecutable,
                          GenericType<T> returnType) {
        super(instance, rawExecutable, returnType, getInvoker(instance));
    }

    protected TypedMethod(Object instance,
                          Method rawExecutable) {
        super(instance, rawExecutable, GenericType.of(rawExecutable.getGenericReturnType()), getInvoker(instance));
    }

    public static <T> TypedMethod<T> ofTypedStatic(Method method) {
        return new TypedMethod<>(null, method);
    }

    public static <T> TypedMethod<T> ofTypedInstance(Object instance, Method method) {
        return new TypedMethod<>(instance, method);
    }

    @Override
    protected Method getRawExecutable() {
        return super.getRawExecutable();
    }

    @Override
    public GenericType<T> getType() {
        return (GenericType<T>) super.getType();
    }

    @Override
    public TypedMethodInvoker<T> getInvoker() {
        return (TypedMethodInvoker<T>) super.getInvoker();
    }

    private static <T> Function<GenericExecutable, TypedMethodInvoker<T>> getInvoker(Object instance) {
        return (ex) ->
                instance == null
                        ? TypedMethodInvoker.ofStatic((TypedMethod<T>) ex)
                        : TypedMethodInvoker.ofInstance(instance, (TypedMethod<T>) ex);
    }
}

package me.tr.jgot.beans.components.executable.method;

import me.tr.utilities.validators.Preconditions;

@SuppressWarnings("unchecked")
public class TypedMethodInvoker<T> extends MethodInvoker {

    protected TypedMethodInvoker(TypedMethod<T> executable, Object instance) {
        super(executable, instance);
    }

    static <T> TypedMethodInvoker<T> ofStatic(TypedMethod<T> method) {
        return new TypedMethodInvoker<>(method, null);
    }

    static <T> TypedMethodInvoker<T> ofInstance(Object instance, TypedMethod<T> method) {
        Preconditions.parameterNotNull(instance, "instance");

        return new TypedMethodInvoker<>(method, instance);
    }

    @Override
    public TypedMethod<T> getExecutable() {
        return (TypedMethod<T>) super.getExecutable();
    }

    @Override
    public T invoke(Object... args) {
        return (T) super.invoke(args);
    }
}

package me.tr.jgot.beans.components.executable.constructor;

import me.tr.jgot.beans.components.executable.ExecutableInvoker;
import me.tr.jgot.exceptions.GenericError;

import java.lang.reflect.Constructor;

@SuppressWarnings("unchecked")
public class ConstructorInvoker<T> extends ExecutableInvoker {

    protected ConstructorInvoker(GenericConstructor<T> executable) {
        super(executable, null);
    }

    @Override
    public GenericConstructor<T> getExecutable() {
        return (GenericConstructor<T>) super.getExecutable();
    }

    private Constructor<T> getRawExecutable() {
        return getExecutable().getRawExecutable();
    }

    static <T> ConstructorInvoker<T> of(GenericConstructor<T> constructor) {
        return new ConstructorInvoker<>(constructor);
    }

    @Override
    public T invoke(Object... args) {
        return (T) super.invoke(args);
    }

    @Override
    protected T invoke0(Object... args) {
        try {
            return getRawExecutable().newInstance(args);
        } catch (Exception e) {
            throw new GenericError("An error occurs while invoking method " + getExecutable(), e);
        }
    }
}

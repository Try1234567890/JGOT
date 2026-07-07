package me.tr.jgot.beans.components.executable.method;

import me.tr.jgot.beans.components.executable.ExecutableInvoker;
import me.tr.jgot.exceptions.GenericError;
import me.tr.utilities.validators.Preconditions;

import java.lang.reflect.Method;

public class MethodInvoker extends ExecutableInvoker {

    protected MethodInvoker(GenericMethod executable,
                            Object instance) {
        super(executable, instance);
    }

    static MethodInvoker ofStatic(GenericMethod method) {
        return new MethodInvoker(method, null);
    }

    static MethodInvoker ofInstance(Object instance, GenericMethod method) {
        Preconditions.parameterNotNull(instance, "instance");

        return new MethodInvoker(method, instance);
    }

    @Override
    public GenericMethod getExecutable() {
        return (GenericMethod) super.getExecutable();
    }

    private Method getRawExecutable() {
        return getExecutable().getRawExecutable();
    }

    @Override
    protected Object invoke0(Object... args) {
        try {
            return getRawExecutable().invoke(getInstance(), args);
        } catch (Exception e) {
            throw new GenericError("An error occurs while invoking method " + getExecutable(), e);
        }
    }
}

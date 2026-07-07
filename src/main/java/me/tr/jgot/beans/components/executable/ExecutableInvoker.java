package me.tr.jgot.beans.components.executable;

import me.tr.jgot.annotations.filters.Essential;
import me.tr.jgot.beans.components.executable.parameters.GenericParameter;
import me.tr.jgot.exceptions.TypeMismatchException;
import me.tr.utilities.validators.Preconditions;

import java.lang.reflect.Executable;

public abstract class ExecutableInvoker {
    private final GenericExecutable executable;
    private final Object instance;

    protected ExecutableInvoker(GenericExecutable executable,
                                Object instance) {
        this.executable = Preconditions.parameterNotNull(executable, "executable");
        this.instance = instance;
    }

    public GenericExecutable getExecutable() {
        return executable;
    }

    private Executable getRawExecutable() {
        return getExecutable().getRawExecutable();
    }

    public Object getInstance() {
        return instance;
    }

    public GenericParameter[] getParameters() {
        return getExecutable().getParameters();
    }

    public Object invoke(Object... args) {
        ensureArgs(args);
        return invoke0(args);
    }

    protected abstract Object invoke0(Object... args);

    private void ensureArgs(Object[] args) {
        if (args == null) {
            throw new NullPointerException("Cannot provide null as executable arguments for " + getExecutable().toSimpleString());
        }

        if (args.length != getParameters().length) {
            throw new IllegalArgumentException("The arguments amount do not correspond with the parameters amount of " + getExecutable().toSimpleString());
        }

        for (int i = 0; i < args.length; i++) {
            GenericParameter parameter = getParameters()[i];
            Object arg = args[i];

            if (arg == null) {
                if (parameter.getType().isPrimitive()) {
                    throw new IllegalArgumentException("Cannot provide null value for primitive type parameter: " +
                            parameter.toSimpleString());
                }
                if (parameter.isAnnotationAssignable(Essential.class) != null) {
                    throw new IllegalArgumentException("Cannot accept null value for @Essential parameter: " +
                            parameter.toSimpleString());
                }
                continue;
            }

            Class<?> argClass = arg.getClass();

            if (!parameter.getType().isAssignableFrom(argClass)) {
                throw new TypeMismatchException("The value found for parameter " + parameter + " is not assignable from the parameter type. " +
                        "The value type is: " + argClass.getTypeName() + "; The parameter type is: " + parameter.getType().getTypeName());
            }

        }
    }
}


















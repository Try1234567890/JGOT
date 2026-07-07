package me.tr.jgot.beans.components.executable;

import me.tr.jgot.beans.components.Component;
import me.tr.jgot.beans.components.ComponentUtils;
import me.tr.jgot.beans.components.InstanceComponent;
import me.tr.jgot.beans.components.executable.parameters.GenericParameter;
import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.utility.Logger;
import me.tr.utilities.validators.Preconditions;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Modifier;
import java.lang.reflect.Parameter;
import java.util.Arrays;
import java.util.Optional;
import java.util.function.Function;

public class GenericExecutable implements Component, InstanceComponent {
    private final Executable rawExecutable;
    private final GenericType<?> declaring;
    private final GenericType<?> type;
    private final GenericParameter[] parameters;
    private final Object instance;
    private final ExecutableInvoker invoker;

    protected GenericExecutable(Executable rawExecutable,
                                GenericType<?> declaring,
                                GenericType<?> type,
                                GenericParameter[] parameters,
                                Object instance,
                                ExecutableInvoker invoker) {
        this.rawExecutable = Preconditions.parameterNotNull(rawExecutable, "rawExecutable");
        this.declaring = Preconditions.parameterNotNull(declaring, "declaring");
        this.type = Preconditions.simpleNotNull(type, declaring);
        this.parameters = Preconditions.parameterNotNull(parameters, "parameters");
        this.instance = Preconditions.parameterNotNull(instance, "instance");
        this.invoker = Preconditions.parameterNotNull(invoker, "invoker");
    }

    protected GenericExecutable(Object instance,
                                Executable rawExecutable,
                                GenericType<?> type,
                                GenericParameter[] parameters,
                                Function<GenericExecutable, ? extends ExecutableInvoker> invoker) {
        this.rawExecutable = Preconditions.parameterNotNull(rawExecutable, "rawExecutable");
        this.declaring = GenericType.of(rawExecutable.getDeclaringClass());
        this.type = Preconditions.simpleNotNull(type, declaring);

        this.instance = ComponentUtils.checkInstance(
                getType().getTypeClass(),
                instance,
                Modifier.isStatic(getModifiers()) || rawExecutable instanceof Constructor<?>,
                this::toSimpleString
        );
        ComponentUtils.setAccessible(rawExecutable, instance, this::toSimpleString);

        this.parameters = Preconditions.simpleNotNull(parameters, new GenericParameter[0]);
        this.invoker = Preconditions.parameterNotNull(invoker, "invoker").apply(this);
    }

    protected GenericExecutable(Object instance,
                                Executable rawExecutable,
                                GenericType<?> type,
                                Function<GenericExecutable, ? extends ExecutableInvoker> invoker) {
        this.rawExecutable = Preconditions.parameterNotNull(rawExecutable, "rawExecutable");
        this.declaring = GenericType.of(rawExecutable.getDeclaringClass());
        this.type = Preconditions.simpleNotNull(type, declaring);

        int paramsCount = rawExecutable.getParameterCount();
        this.parameters = new GenericParameter[paramsCount];
        for (int i = 0; i < paramsCount; i++) {
            Parameter parameter = rawExecutable.getParameters()[i];
            GenericType<?> paramType = GenericType.of(rawExecutable.getGenericParameterTypes()[i]);
            this.parameters[i] = new GenericParameter(this, parameter, paramType);
        }

        this.instance = ComponentUtils.checkInstance(
                getType().getTypeClass(),
                instance,
                Modifier.isStatic(getModifiers()) || rawExecutable instanceof Constructor<?>,
                this::toSimpleString
        );

        ComponentUtils.setAccessible(rawExecutable, instance, this::toSimpleString);
        this.invoker = Preconditions.parameterNotNull(invoker, "invoker").apply(this);
    }


    protected GenericExecutable(Object instance,
                                Executable rawExecutable,
                                Function<GenericExecutable, ? extends ExecutableInvoker> invoker) {
        this(instance, rawExecutable, null, invoker);
    }

    // protected access permit to retrieve the raw
    // executable from the GenericExecutableInvoker.
    protected Executable getRawExecutable() {
        return rawExecutable;
    }

    public ExecutableInvoker getInvoker() {
        return invoker;
    }

    public GenericParameter[] getParameters() {
        return parameters;
    }

    public int getParametersCount() {
        return getParameters().length;
    }

    @Override
    public int getModifiers() {
        return rawExecutable.getModifiers();
    }

    @Override
    public GenericType<?> getType() {
        return type;
    }

    public GenericType<?> getDeclaring() {
        return declaring;
    }

    @Override
    public Annotation[] getAnnotations() {
        return rawExecutable.getAnnotations();
    }

    @Override
    public boolean hasAnnotation(Class<? extends Annotation> annCls) {
        return rawExecutable.isAnnotationPresent(annCls);
    }

    @Override
    public AnnotationPosition isAnnotationAssignable(Class<? extends Annotation> annCls) {
        if (hasAnnotation(annCls)) {
            Logger.debug("The " + annCls + " is found on the " + toSimpleString());
            return AnnotationPosition.EXECUTABLE;
        } else if (getDeclaring().hasAnnotation(annCls)) {
            Logger.debug("The " + annCls + " is found on the " + toSimpleString() + " declaring class");
            return AnnotationPosition.CLASS;
        } else if (getType().hasAnnotation(annCls)) {
            Logger.debug("The " + annCls + " is found on the " + toSimpleString() + " type");
            return AnnotationPosition.TYPE;
        }
        Logger.debug("The " + annCls + " is not assignable from " + toSimpleString());
        return null;
    }

    @Override
    public <A extends Annotation> Optional<A> getAnnotation(Class<A> annCls) {
        return Optional.ofNullable(rawExecutable.getAnnotation(annCls));
    }

    @Override
    public <A extends Annotation> Optional<A> getAssignableAnnotation(Class<A> annCls, AnnotationPosition position) {
        return switch (position) {
            case EXECUTABLE -> getAnnotation(annCls);
            case CLASS -> getDeclaring().getAnnotation(annCls);
            case TYPE -> getType().getAnnotation(annCls);
            case null, default -> Optional.empty();
        };
    }

    @Override
    public String toString() {
        return "GenericExecutable[" +
                "Declaring=" + declaring +
                ", Parameters=" + String.join(", ", Arrays.stream(parameters).map(GenericParameter::toString).toList()) +
                ", Instance=" + (hasInstance() ? instance : "Not specified.") +
                ']';
    }

    @Override
    public String toSimpleString() {
        return getDeclaring().toSimpleString() + " executable " + getType().toSimpleString() + " " + getName() +
                "(" + String.join(", ", Arrays.stream(parameters).map(GenericParameter::toString).toList()) + ");";
    }

    @Override
    public Object getInstance() {
        return instance;
    }

    @Override
    public String getRawName() {
        return rawExecutable.getName();
    }

    @Override
    public String getName() {
        return rawExecutable.getName();
    }
}

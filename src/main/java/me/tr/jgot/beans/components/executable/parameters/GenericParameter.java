package me.tr.jgot.beans.components.executable.parameters;

import me.tr.jgot.beans.components.Component;
import me.tr.jgot.beans.components.executable.GenericExecutable;
import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.utility.Logger;
import me.tr.utilities.validators.Preconditions;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Parameter;
import java.util.Optional;

public class GenericParameter implements Component {
    /*Protected to permit the copy of a GenericParameter to a ValuedParameter*/
    protected final Parameter rawParameter;
    private final Field field;
    private final String name;
    private final GenericExecutable declaring;
    private final GenericType<?> type;

    public GenericParameter(GenericExecutable declaring,
                            Parameter rawParameter,
                            GenericType<?> type,
                            String name) {
        this.declaring = Preconditions.parameterNotNull(declaring, "declaring");
        this.rawParameter = Preconditions.parameterNotNull(rawParameter, "rawParameter");
        this.type = Preconditions.parameterNotNull(type, "type");
        this.name = ParameterUtils.getName(rawParameter, name);
        this.field = ParameterUtils.getField(rawParameter, name);
    }

    public GenericParameter(GenericExecutable declaring,
                            Parameter rawParameter,
                            GenericType<?> type) {
        this.declaring = Preconditions.parameterNotNull(declaring, "declaring");
        this.rawParameter = Preconditions.parameterNotNull(rawParameter, "rawParameter");
        this.type = Preconditions.parameterNotNull(type, "type");
        this.name = ParameterUtils.getName(rawParameter, NO_NAME);
        this.field = ParameterUtils.getField(rawParameter, name);
    }

    public Field getField() {
        return field;
    }

    public boolean hasField() {
        return field != null;
    }

    public GenericExecutable getDeclaring() {
        return declaring;
    }

    @Override
    public int getModifiers() {
        return rawParameter.getModifiers();
    }

    @Override
    public GenericType<?> getType() {
        return type;
    }

    @Override
    public Annotation[] getAnnotations() {
        return rawParameter.getAnnotations();
    }

    @Override
    public boolean hasAnnotation(Class<? extends Annotation> annCls) {
        return rawParameter.isAnnotationPresent(annCls);
    }

    @Override
    public <A extends Annotation> Optional<A> getAnnotation(Class<A> annCls) {
        return Optional.ofNullable(rawParameter.getAnnotation(annCls));
    }

    @Override
    public AnnotationPosition isAnnotationAssignable(Class<? extends Annotation> annCls) {
        if (hasAnnotation(annCls)) {
            Logger.debug("The " + annCls + " is found on the " + toSimpleString());
            return AnnotationPosition.PARAMETER;
        } else if (getDeclaring().hasAnnotation(annCls)) {
            Logger.debug("The " + annCls + " is found on the " + toSimpleString() + " declaring executable.");
            return AnnotationPosition.EXECUTABLE;
        } else if (getDeclaring().getDeclaring().hasAnnotation(annCls)) {
            Logger.debug("The " + annCls + " is found on the " + toSimpleString() + " declaring executable class.");
            return AnnotationPosition.TYPE;
        } else if (getType().hasAnnotation(annCls)) {
            Logger.debug("The " + annCls + " is found on the " + toSimpleString() + " parameter type.");
            return AnnotationPosition.TYPE;
        } else if (hasField() && getField().isAnnotationPresent(annCls)) {
            Logger.debug("The " + annCls + " is found on the " + toSimpleString() + " field.");
            return AnnotationPosition.FIELD;
        }

        return null;
    }

    @Override
    public <A extends Annotation> Optional<A> getAssignableAnnotation(Class<A> annCls, AnnotationPosition position) {
        return switch (position) {
            case CLASS -> getDeclaring().getDeclaring().getAnnotation(annCls);
            case EXECUTABLE -> getDeclaring().getAnnotation(annCls);
            case FIELD -> Optional.ofNullable(getField().getAnnotation(annCls));
            case TYPE -> getType().getAnnotation(annCls);
            case PARAMETER -> getAnnotation(annCls);
            case null -> Optional.empty();
        };
    }

    @Override
    public String toString() {
        return "GenericParameter[" +
                "Field: " + (hasField() ? field : "Not specified.") +
                ", Name: " + (hasName() ? "'" + getName() + "'" : "Not specified.") +
//                ", Declaring: " + declaring +
                ", Type: " + type +
                ']';
    }

    @Override
    public String toSimpleString() {
        return "Parameter " + (hasName() ? "'" + getName() + "'" : "") + " of " + getDeclaring().toSimpleString();
    }

    @Override
    public String getRawName() {
        return rawParameter.isNamePresent() ? rawParameter.getName() : name;
    }

    @Override
    public String getName() {
        return name;
    }
}

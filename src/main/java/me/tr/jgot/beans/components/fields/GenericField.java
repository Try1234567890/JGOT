package me.tr.jgot.beans.components.fields;

import me.tr.jgot.beans.components.ComponentUtils;
import me.tr.jgot.beans.components.fields.systems.ValueRetriever;
import me.tr.jgot.beans.components.fields.systems.ValueSetter;
import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.utility.Logger;
import me.tr.utilities.validators.Preconditions;

import java.io.Flushable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Optional;

public class GenericField implements FieldComponent, Flushable {
    private final Field rawField;
    private final String name;
    private final GenericType<?> type;
    private final GenericType<?> declaring;
    private final ValueRetriever retriever;
    private final ValueSetter setter;
    private final Object instance;

    private GenericField(Field rawField,
                         Object instance) {
        this.rawField = Preconditions.parameterNotNull(rawField, "rawField");

        this.name = new FieldNamingStrategyApplier(rawField).apply();
        this.type = GenericType.of(rawField.getGenericType());
        this.declaring = GenericType.of(rawField.getDeclaringClass());


        this.instance = ComponentUtils.checkInstance(rawField.getClass(), instance, Modifier.isStatic(getModifiers()), this::toSimpleString);
        ComponentUtils.setAccessible(rawField, this.instance, this::toSimpleString);

        /* Values managers also performs instance integrity checks.
         * E.g: If the instance is null but the field is a non-static field.
         *      If the declaring class of field is not assignable from instance.
         */
        this.retriever = this.instance == null
                ? ValueRetriever.ofStatic(rawField)
                : ValueRetriever.ofInstance(this.instance, rawField);
        this.setter = this.instance == null
                ? ValueSetter.ofStatic(retriever.get(), rawField)
                : ValueSetter.ofInstance(retriever.get(), this.instance, rawField);
    }

    public static GenericField ofStatic(Field rawField) {
        return new GenericField(rawField, null);
    }

    public static GenericField ofInstance(Object instance, Field rawField) {
        Preconditions.parameterNotNull(instance, "instance");
        return new GenericField(rawField, instance);
    }


    @Override
    public int getModifiers() {
        return rawField.getModifiers();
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
        return rawField.getAnnotations();
    }

    @Override
    public boolean hasAnnotation(Class<? extends Annotation> annCls) {
        return rawField.isAnnotationPresent(annCls);
    }

    @Override
    public <A extends Annotation> Optional<A> getAnnotation(Class<A> annCls) {
        return Optional.ofNullable(rawField.getAnnotation(annCls));
    }

    @Override
    public AnnotationPosition isAnnotationAssignable(Class<? extends Annotation> annCls) {
        if (hasAnnotation(annCls)) {
            Logger.debug("The " + annCls + " is found on the " + toSimpleString());
            return AnnotationPosition.FIELD;
        } else if (getDeclaring().hasAnnotation(annCls)) {
            Logger.debug("The " + annCls + " is found on the " + toSimpleString() + " declaring class.");
            return AnnotationPosition.CLASS;
        } else if (getType().hasAnnotation(annCls)) {
            Logger.debug("The " + annCls + " is found on the " + toSimpleString() + " type.");
            return AnnotationPosition.TYPE;
        }
        Logger.debug("The " + annCls + " is not assignable from " + toSimpleString());
        return null;
    }

    @Override
    public <A extends Annotation> Optional<A> getAssignableAnnotation(Class<A> annCls, AnnotationPosition position) {
        return switch (position) {
            case FIELD -> getAnnotation(annCls);
            case CLASS -> getDeclaring().getAnnotation(annCls);
            case TYPE -> getType().getAnnotation(annCls);
            case null, default -> Optional.empty();
        };
    }

    @Override
    public String getRawName() {
        return rawField.getName();
    }

    @Override
    public String getName() {
        return name;
    }

    public Object getValue() {
        return setter().getCachedValue();
    }

    public ValueSetter setter() {
        return setter;
    }

    public ValueRetriever retriever() {
        return retriever;
    }

    @Override
    public Object getInstance() {
        return instance;
    }

    @Override
    public void flush() {
        setter().flush();
    }

    @Override
    public String toString() {
        return "GenericField[" +
                "RawField: " + rawField +
                ", Name: '" + name + '\'' +
                ", Type: " + type +
                ", Declaring: " + declaring +
                ", Instance: " + (hasInstance() ? instance.getClass().getTypeName() : "Not specified.") +
                ']';
    }

    public String toSimpleString() {
        return getDeclaring().getClassName() + " field " + getType().getTypeName() + " '" + getRawName() + "'";
    }
}



































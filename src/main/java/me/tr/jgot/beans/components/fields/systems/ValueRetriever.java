package me.tr.jgot.beans.components.fields.systems;

import me.tr.jgot.exceptions.GenericError;
import me.tr.jgot.utility.Logger;
import me.tr.utilities.validators.Preconditions;

import java.lang.reflect.Field;
import java.util.Optional;

@SuppressWarnings("unchecked")
public final class ValueRetriever {
    private final Field field;
    private final Object instance;

    private ValueRetriever(Field field, Object instance) {
        this.field = Preconditions.parameterNotNull(field, "field");
        this.instance = instance;
    }

    public static ValueRetriever ofStatic(Field field) {
        return new ValueRetriever(field, null);
    }

    public static ValueRetriever ofInstance(Object instance, Field field) {
        Preconditions.parameterNotNull(instance, "instance");
        return new ValueRetriever(field, instance);
    }

    public Field getField() {
        return field;
    }

    public Object get() {
        try {
            return getField().get(instance);
        } catch (IllegalAccessException e) {
            throw new GenericError("Cannot retrieve value of " + field + " due to accessibility errors.", e);
        }
    }

    public <T> Optional<T> as(Class<T> cls) {
        return Optional.ofNullable(asOrNull(cls));
    }

    public <T> T asOr(Class<T> cls, T or) {
        Optional<T> as = as(cls);
        return as.isPresent() ? as.get() : or;
    }

    public <T> T asOrThrow(Class<T> cls) {
        Object value = get();

        if (value == null) {
            Logger.debug("The value of " + field + " is null.");
            return null;
        }

        if (!cls.isAssignableFrom(value.getClass())) {
            throw new NullPointerException("The value of " + field + " is not assignable from " +
                    cls + ". Value type is: " + value.getClass());
        }

        return (T) value;
    }

    public <T> T asOrNull(Class<T> cls) {
        Object value = get();

        if (value == null) {
            Logger.debug("The value of " + field + " is null.");
            return null;
        }

        if (!cls.isAssignableFrom(value.getClass())) {
            Logger.debug("The value of " + field + " is not assignable from " + cls + ". Value type is: " + value.getClass());
            return null;
        }

        return (T) value;
    }
}
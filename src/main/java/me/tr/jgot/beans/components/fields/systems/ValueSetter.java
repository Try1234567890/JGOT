package me.tr.jgot.beans.components.fields.systems;

import me.tr.jgot.annotations.filters.Essential;
import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.exceptions.GenericError;
import me.tr.jgot.exceptions.TypeMismatchException;
import me.tr.jgot.utility.Logger;
import me.tr.utilities.validators.Preconditions;

import java.lang.reflect.Field;

public class ValueSetter {
    private final Field field;
    private final GenericType<?> fieldType;
    private final Object instance;
    private final Object initValue;
    private Object cachedValue;

    private ValueSetter(Field field,
                        Object instance,
                        Object initValue) {
        this.field = Preconditions.parameterNotNull(field, "field");
        this.fieldType = GenericType.of(field.getGenericType());
        this.instance = instance;

        this.initValue = initValue;
        this.cachedValue = initValue;
    }

    public static ValueSetter ofStatic(Object initValue, Field field) {
        return new ValueSetter(field, null, initValue);
    }

    public static ValueSetter ofInstance(Object initValue, Object instance, Field field) {
        return new ValueSetter(field, instance, initValue);
    }

    private Object getInitValue() {
        return initValue;
    }

    public Object getCachedValue() {
        return cachedValue;
    }

    public Field getField() {
        return field;
    }

    public void set(Object value) {
        ensureType(value);
        this.cachedValue = value;
    }

    private void ensureType(Object value) {
        if (value == null) {
            if (field.isAnnotationPresent(Essential.class)) {
                throw new GenericError("The value for field is null but " + field +
                        " is annotated with @Essential.");
            }
            Logger.debug("The value for field is null and " + field + " accepts null values.");
            return;
        }

        if (!fieldType.isAssignableFrom(value.getClass())) {
            throw new TypeMismatchException("The " + field + " type is not assignable from the value that should be set as value. " +
                    "The value type is " + value.getClass().getTypeName());
        }
    }

    public boolean isValueChanged() {
        return initValue != cachedValue;
    }

    public void flush() {
        try {
            if (!isValueChanged()) {
                Logger.debug("Stopping value flushing of " + field + ". The is not changed.");
                return;
            }
            getField().set(instance, cachedValue);
        } catch (IllegalAccessException e) {
            throw new GenericError("Cannot flush value to " + field + " due to accessibility errors.", e);
        }
    }
}












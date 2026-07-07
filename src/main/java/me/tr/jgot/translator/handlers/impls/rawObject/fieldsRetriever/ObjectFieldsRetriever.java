package me.tr.jgot.translator.handlers.impls.rawObject.fieldsRetriever;

import me.tr.jgot.annotations.filters.ignore.*;
import me.tr.jgot.beans.components.AnnotatedComponent;
import me.tr.jgot.beans.components.fields.GenericField;
import me.tr.jgot.utility.Logger;
import me.tr.utilities.validators.Preconditions;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class ObjectFieldsRetriever implements GenericFieldsRetriever {

    @Override
    public List<GenericField> getFields(Object instance, Predicate<GenericField> predicate) {
        Preconditions.parameterNotNull(instance, "instance");
        Preconditions.parameterNotNull(predicate, "predicate");

        List<GenericField> fields = new ArrayList<>();

        for (Field rawField : getRawFields(instance)) {
            GenericField field = GenericField.ofInstance(instance, rawField);
            if (predicate.test(field)) {
                Logger.debug("The field " + field.toSimpleString() + " has been skipped from predicate.");
                continue;
            }

            if (isIgnoredFromAnnotations(field)) {
                continue;
            }

            fields.add(field);
        }

        return fields;
    }

    private Field[] getRawFields(Object instance) {
        Class<?> cls = instance.getClass();
        return cls.getDeclaredFields();
    }

    private boolean isIgnoredFromAnnotations(GenericField field) {
        if (isFieldAnnotatedWith(field, Ignore.class)) {
            Logger.debug(field + " has annotation @Ignore.");
            return true;
        }

        if (isFieldAnnotatedWith(field, IgnoreFinal.class) && Modifier.isFinal(field.getModifiers())) {
            Logger.debug(field + " has annotation @IgnoreFinal and is Final.");
            return true;
        }

        if (isFieldAnnotatedWith(field, IgnorePrivate.class) && Modifier.isPrivate(field.getModifiers())) {
            Logger.debug(field + " has annotation @IgnorePrivate and is Private.");
            return true;
        }

        if (isFieldAnnotatedWith(field, IgnoreProtected.class) && Modifier.isProtected(field.getModifiers())) {
            Logger.debug(field + " has annotation @IgnoreProtected and is Protected.");
            return true;
        }

        if (isFieldAnnotatedWith(field, IgnorePublic.class) && Modifier.isPublic(field.getModifiers())) {
            Logger.debug(field + " has annotation @IgnorePublic and is Public.");
            return true;
        }

        if (isFieldAnnotatedWith(field, IgnoreStatic.class) && Modifier.isStatic(field.getModifiers())) {
            Logger.debug(field + " has annotation @IgnoreStatic and is Static.");
            return true;
        }

        if (isFieldAnnotatedWith(field, IgnoreTransient.class) && Modifier.isTransient(field.getModifiers())) {
            Logger.debug(field + " has annotation @IgnoreTransient and is Transient.");
            return true;
        }

        if (isFieldAnnotatedWith(field, IgnoreVolatile.class) && Modifier.isVolatile(field.getModifiers())) {
            Logger.debug(field + " has annotation @IgnoreVolatile and is Volatile.");
            return true;
        }

        return false;
    }

    private boolean isFieldAnnotatedWith(GenericField field, Class<? extends Annotation> ann) {
        AnnotatedComponent.AnnotationPosition pos = field.isAnnotationAssignable(ann);
        return (pos == AnnotatedComponent.AnnotationPosition.CLASS || pos == AnnotatedComponent.AnnotationPosition.FIELD);
    }
}




























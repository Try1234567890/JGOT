package me.tr.jgot.translator.handlers.impls.rawObject.fieldsRetriever;

import me.tr.jgot.beans.components.fields.GenericField;
import me.tr.jgot.translator.TranslatorTask;
import me.tr.jgot.utility.Logger;
import me.tr.utilities.validators.Preconditions;

import java.lang.reflect.Modifier;
import java.util.List;
import java.util.function.Predicate;

public class TaskFieldsRetriever extends ObjectFieldsRetriever {
    private final TranslatorTask<?, ?> task;

    public TaskFieldsRetriever(TranslatorTask<?, ?> task) {
        this.task = Preconditions.parameterNotNull(task, "task");
    }

    public TranslatorTask<?, ?> getTask() {
        return task;
    }

    public List<GenericField> getTaskObjectFields() {
        return getTaskObjectFields(this::isIgnoredFromTaskOptions);
    }

    public List<GenericField> getTaskObjectFields(Predicate<GenericField> predicate) {
        return getFields(getTask().getObject(), predicate);
    }

    @Override
    public List<GenericField> getFields(Object instance, Predicate<GenericField> predicate) {
        return super.getFields(instance, this::isIgnoredFromTaskOptions);
    }

    private boolean isIgnoredFromTaskOptions(GenericField field) {
        if (getTask().getTranslatorOptions().IGNORE_FINAL_FIELDS.get() && Modifier.isFinal(field.getModifiers())) {
            Logger.debug("Task option \"IGNORE_FINAL_FIELDS\" is TRUE and " + field + " is Final.");
            return true;
        }

        if (getTask().getTranslatorOptions().IGNORE_PRIVATE_FIELDS.get() && Modifier.isPrivate(field.getModifiers())) {
            Logger.debug("Task option \"IGNORE_PRIVATE_FIELDS\" is TRUE and " + field + " is Private.");
            return true;
        }

        if (getTask().getTranslatorOptions().IGNORE_PROTECTED_FIELDS.get() && Modifier.isProtected(field.getModifiers())) {
            Logger.debug("Task option \"IGNORE_PROTECTED_FIELDS\" is TRUE and " + field + " is Protected.");
            return true;
        }

        if (getTask().getTranslatorOptions().IGNORE_PUBLIC_FIELDS.get() && Modifier.isPublic(field.getModifiers())) {
            Logger.debug("Task option \"IGNORE_PUBLIC_FIELDS\" is TRUE and " + field + " is Public.");
            return true;
        }

        if (getTask().getTranslatorOptions().IGNORE_STATIC_FIELDS.get() && Modifier.isStatic(field.getModifiers())) {
            Logger.debug("Task option \"IGNORE_STATIC_FIELDS\" is TRUE and " + field + " is Static.");
            return true;
        }

        if (getTask().getTranslatorOptions().IGNORE_TRANSIENT_FIELDS.get() && Modifier.isTransient(field.getModifiers())) {
            Logger.debug("Task option \"IGNORE_TRANSIENT_FIELDS\" is TRUE and " + field + " is Transient.");
            return true;
        }

        if (getTask().getTranslatorOptions().IGNORE_VOLATILE_FIELDS.get() && Modifier.isVolatile(field.getModifiers())) {
            Logger.debug("Task option \"IGNORE_VOLATILE_FIELDS\" is TRUE and " + field + " is Volatile.");
            return true;
        }

        return false;
    }
}




























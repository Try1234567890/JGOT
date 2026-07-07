package me.tr.jgot.deserializer.handlers.impls.containers;

import me.tr.jgot.annotations.filters.NonEmpty;
import me.tr.jgot.beans.components.AnnotatedComponent;
import me.tr.jgot.deserializer.DeserializerTask;
import me.tr.jgot.deserializer.handlers.DeserializerHandler;
import me.tr.jgot.exceptions.DeserializationException;

public abstract class ContainerDeserializerHandler<IN, OUT> extends DeserializerHandler<IN, OUT> {
    private final boolean allowEmpty;

    protected ContainerDeserializerHandler(DeserializerTask<IN, OUT> task) {
        super(task);
        this.allowEmpty = allowEmpty();
    }

    private boolean allowEmpty() {
        AnnotatedComponent.AnnotationPosition pos = getTask().getSource().isAnnotationAssignable(NonEmpty.class);
        return (pos == null || pos == AnnotatedComponent.AnnotationPosition.TYPE) ||
                getTask().getTranslatorOptions().ALLOW_EMPTY_CONTAINERS.get();
    }

    @Override
    public void handle() {
        handleContainer();

        OUT res = getTask().getResultReference();

        if (isEmpty(res) && !isEmptyAllowed()) {
            throw new DeserializationException("The container object of " + getTask() + " cannot be empty.");
        }
    }

    public abstract void handleContainer();

    public abstract int size(OUT res);

    public boolean isEmpty(OUT res) {
        return size(res) == 0;
    }

    public boolean isEmptyAllowed() {
        return allowEmpty;
    }
}

package me.tr.jgot.serializer.handlers.impls.containers;

import me.tr.jgot.annotations.filters.NonEmpty;
import me.tr.jgot.beans.components.AnnotatedComponent;
import me.tr.jgot.exceptions.SerializationException;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;

public abstract class ContainerSerializerHandler<IN, OUT> extends SerializerHandler<IN, OUT> {
    private final boolean allowEmpty;


    protected ContainerSerializerHandler(SerializerTask<IN, OUT> task) {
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
        if (isEmpty() && !isEmptyAllowed()) {
            throw new SerializationException("The container object of " + getTask() + " cannot be empty.");
        }

        handleContainer();
    }

    public abstract void handleContainer();

    public abstract int size();

    public boolean isEmpty() {
        return size() == 0;
    }

    public boolean isEmptyAllowed() {
        return allowEmpty;
    }
}

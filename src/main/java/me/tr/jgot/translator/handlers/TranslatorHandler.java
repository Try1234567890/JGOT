package me.tr.jgot.translator.handlers;

import me.tr.jgot.beans.components.Component;
import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.translator.TranslatorTask;
import me.tr.utilities.validators.Preconditions;

import java.util.Map;

public abstract class TranslatorHandler<IN, OUT> {
    private final TranslatorTask<IN, OUT> task;

    protected TranslatorHandler(TranslatorTask<IN, OUT> task) {
        this.task = Preconditions.parameterNotNull(task, "task");
    }

    public TranslatorTask<IN, OUT> getTask() {
        return task;
    }

    protected IN getObject() {
        return getTask().getObject();
    }

    protected GenericType<IN> getObjectType() {
        return getTask().getObjectType();
    }

    protected Component getSource() {
        return getTask().getSource();
    }

    protected OUT newInstanceOfOutputType() {
        return getTask().getSystems().getInstancer().newInstance(getTask().getOutputType());
    }

    protected OUT newInstanceOfOutputType(Map<String, Object> params) {
        return getTask().getSystems().getInstancer().newInstance(getTask().getOutputType(), params);
    }

    public void complete(OUT result) {
        getTask().complete(result);
    }

    public abstract void handle();

    public abstract TranslatorHandlerFacade<IN, OUT> getFacade();

    @Override
    public String toString() {
        return "Handler of " + task;
    }
}

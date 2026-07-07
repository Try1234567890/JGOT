package me.tr.jgot.deserializer.handlers;

import me.tr.jgot.deserializer.DeserializerTask;
import me.tr.jgot.translator.handlers.TranslatorHandler;

public abstract class DeserializerHandler<IN, OUT> extends TranslatorHandler<IN, OUT> {

    protected DeserializerHandler(DeserializerTask<IN, OUT> task) {
        super(task);
    }

    @Override
    public DeserializerTask<IN, OUT> getTask() {
        return (DeserializerTask<IN, OUT>) super.getTask();
    }
}

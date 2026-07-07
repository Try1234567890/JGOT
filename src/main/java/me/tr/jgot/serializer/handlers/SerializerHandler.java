package me.tr.jgot.serializer.handlers;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.translator.handlers.TranslatorHandler;

public abstract class SerializerHandler<IN, OUT> extends TranslatorHandler<IN, OUT> {

    protected SerializerHandler(SerializerTask<IN, OUT> task) {
        super(task);
    }

    @Override
    public SerializerTask<IN, OUT> getTask() {
        return (SerializerTask<IN, OUT>) super.getTask();
    }
}

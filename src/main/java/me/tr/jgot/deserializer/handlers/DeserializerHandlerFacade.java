package me.tr.jgot.deserializer.handlers;

import me.tr.jgot.deserializer.DeserializerTask;
import me.tr.jgot.translator.TranslatorTask;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;

public interface DeserializerHandlerFacade<IN, OUT> extends TranslatorHandlerFacade<IN, OUT> {

    /**
     * Create a new handler instance for the {@code task};
     *
     * @param task The task.
     * @return A new handler instance.
     */
    DeserializerHandler<IN, OUT> newHandler(DeserializerTask<IN, OUT> task);

    /**
     * Checks if this handler, that accept the task as input, can handle the task effectively.
     *
     * @param task The task to check.
     * @return {@code true} if it can handle the task, otherwise {@code false}.
     */
    boolean canHandle(DeserializerTask<IN, OUT> task);


    @Override
    default DeserializerHandler<IN, OUT> newHandler(TranslatorTask<IN, OUT> task) {
        return newHandler((DeserializerTask<IN, OUT>) task);
    }

    @Override
    default boolean canHandle(TranslatorTask<IN, OUT> task) {
        return canHandle((DeserializerTask<IN, OUT>) task);
    }
}

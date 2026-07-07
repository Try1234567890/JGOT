package me.tr.jgot.serializer.handlers;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.translator.TranslatorTask;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;

public interface SerializerHandlerFacade<IN, OUT> extends TranslatorHandlerFacade<IN, OUT> {

    /**
     * Create a new handler instance for the {@code task};
     *
     * @param task The task.
     * @return A new handler instance.
     */
    SerializerHandler<IN, OUT> newHandler(SerializerTask<IN, OUT> task);

    /**
     * Checks if this handler, that accept the task as input, can handle the task effectively.
     *
     * @param task The task to check.
     * @return {@code true} if it can handle the task, otherwise {@code false}.
     */
    boolean canHandle(SerializerTask<IN, OUT> task);


    @Override
    default SerializerHandler<IN, OUT> newHandler(TranslatorTask<IN, OUT> task) {
        return newHandler((SerializerTask<IN, OUT>) task);
    }

    @Override
    default boolean canHandle(TranslatorTask<IN, OUT> task) {
        return canHandle((SerializerTask<IN, OUT>) task);
    }
}

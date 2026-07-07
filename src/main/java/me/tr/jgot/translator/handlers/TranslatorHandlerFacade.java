package me.tr.jgot.translator.handlers;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.translator.TranslatorTask;
import me.tr.jgot.translator.handlers.scopes.Scope;
import me.tr.jgot.translator.handlers.scopes.Scoped;
import me.tr.jgot.utility.cls.ClassUtil;
import me.tr.jgot.utility.priority.Prioritized;

public interface TranslatorHandlerFacade<IN, OUT> extends Scoped, Prioritized<TranslatorHandlerFacade<IN, OUT>> {

    /**
     * Create a new handler instance for the {@code task};
     *
     * @param task The task.
     * @return A new handler instance.
     */
    TranslatorHandler<IN, OUT> newHandler(TranslatorTask<IN, OUT> task);

    /**
     * Checks if this handler, that accept the task as input, can handle the task effectively.
     *
     * @param task The task to check.
     * @return {@code true} if it can handle the task, otherwise {@code false}.
     */
    boolean canHandle(TranslatorTask<IN, OUT> task);

    /**
     * Retrieve the output type of this handler.
     *
     * @return the output type of this handler.
     * @implNote The default implementations retrieve the type of the value specified as {@code IN}
     * in {@link TranslatorHandlerFacade} generics.
     */
    default GenericType<?> getInputType() {
        return ClassUtil.getArgument(getClass(), TranslatorHandlerFacade.class, 0);
    }

    /**
     * Retrieve the output type of this handler.
     *
     * @return the output type of this handler.
     * @implNote The default implementations retrieve the type of the value specified as {@code OUT}
     * in {@link TranslatorHandlerFacade} generics.
     */
    default GenericType<?> getOutputType() {
        return ClassUtil.getArgument(getClass(), TranslatorHandlerFacade.class, 1);
    }

    /**
     * Retrieve the name of this handler.<p>
     * This is used for log purpose.
     *
     * @return The name of the handler.
     * @implNote The default implementation returns the {@link Class#getSimpleName()}.
     */
    default String name() {
        return getClass().getSimpleName();
    }

    @Override
    default int priority() {
        return 0;
    }

    /**
     * Retrieve the scope of this handler.
     *
     * @return the handler scope.
     * @see Scope
     */
    @Override
    Scope getScope();
}

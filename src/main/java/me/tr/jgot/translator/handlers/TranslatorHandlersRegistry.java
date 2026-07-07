package me.tr.jgot.translator.handlers;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.registries.CollectionRegistry;
import me.tr.jgot.translator.TranslatorTask;
import me.tr.jgot.utility.Logger;
import me.tr.utilities.validators.Preconditions;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

@SuppressWarnings("unchecked")
public abstract class TranslatorHandlersRegistry extends CollectionRegistry<TranslatorHandlerFacade<?, ?>> {

    protected TranslatorHandlersRegistry() {
        super(new PriorityQueue<>());
    }

    public abstract List<TranslatorHandlerFacade<Object, Object>> getHandlerFor(TranslatorTask<Object, Object> task);

    public <T> List<TranslatorHandlerFacade<T, Object>> getHandlerWithInputType(GenericType<T> cls) {
        Preconditions.parameterNotNull(cls, "cls");

        List<TranslatorHandlerFacade<T, Object>> handlers = new ArrayList<>();

        for (TranslatorHandlerFacade<?, ?> facade : asCollection()) {
            GenericType<?> handlerInputType = facade.getInputType();
            Preconditions.simpleNotNull(handlerInputType, "The handler " + facade.name() + " input type returned null. " +
                    "If the objective is to allow any type, this method should return \"GenericType#of(Object.class)\".");

            if (!handlerInputType.isAssignableFrom(cls)) {
                Logger.debug("The input type of " + facade.name() + " is not assignable from input type provided. " +
                        "The handler input type is: " + handlerInputType + "; The input type provided is: " + cls);
                continue;
            }

            handlers.add((TranslatorHandlerFacade<T, Object>) facade);
        }

        return handlers;
    }

    public <T> List<TranslatorHandlerFacade<Object, T>> getHandlerWithOutputType(GenericType<T> cls) {
        Preconditions.parameterNotNull(cls, "cls");

        List<TranslatorHandlerFacade<Object, T>> handlers = new ArrayList<>();

        for (TranslatorHandlerFacade<?, ?> facade : asCollection()) {
            GenericType<?> handlerOutputType = facade.getOutputType();
            Preconditions.simpleNotNull(handlerOutputType, "The handler " + facade.name() + " OutputType returned null. " +
                    "If the objective is to allow any type, this method should return \"GenericType#of(Object.class)\".");

            if (!handlerOutputType.isAssignableFrom(cls)) {
                Logger.debug("The output type of " + facade.name() + " is not assignable from output type provided. " +
                        "The handler output type is: " + handlerOutputType + "; The output type provided is: " + cls);
                continue;
            }

            handlers.add((TranslatorHandlerFacade<Object, T>) facade);
        }

        return handlers;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " with " + size() + " handlers";
    }
}











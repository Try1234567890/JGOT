package me.tr.jgot.deserializer.handlers;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.translator.TranslatorTask;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlersRegistry;
import me.tr.jgot.translator.handlers.impls.rawObject.RawObjectDeserializerHandler;
import me.tr.jgot.translator.handlers.impls.savable.NullValuesHandler;
import me.tr.jgot.translator.handlers.impls.savable.PrimitiveDeserializerHandler;
import me.tr.jgot.translator.handlers.impls.savable.WrapperDeserializerHandler;
import me.tr.jgot.utility.Logger;
import me.tr.utilities.validators.Preconditions;

import java.util.ArrayList;
import java.util.List;

public class DeserializerHandlersRegistry extends TranslatorHandlersRegistry {

    private DeserializerHandlersRegistry() {
        registerAll(
                List.of(
                        RawObjectDeserializerHandler.RawObjectDeserializerHandlerFacade.getInstance(),
                        PrimitiveDeserializerHandler.PrimitiveDeserializerHandlerFacade.getInstance(),
                        WrapperDeserializerHandler.WrapperDeserializerHandlerFacade.getInstance(),
                        NullValuesHandler.NullValuesHandlerFacade.getInstance()
                )
        );
    }

    private static class Holder {
        private static final DeserializerHandlersRegistry INSTANCE = new DeserializerHandlersRegistry();
    }

    public static DeserializerHandlersRegistry getInstance() {
        return Holder.INSTANCE;
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<TranslatorHandlerFacade<Object, Object>> getHandlerFor(TranslatorTask<Object, Object> task) {
        Preconditions.parameterNotNull(task, "task");

        List<TranslatorHandlerFacade<Object, Object>> handlers = new ArrayList<>();
        GenericType<?> outType = task.getOutputType();
        GenericType<?> inType = task.getObjectType();

        for (TranslatorHandlerFacade<?, ?> facade : asCollection()) {
            GenericType<?> handlerOutputType = facade.getOutputType();
            GenericType<?> handlerInputType = facade.getInputType();

            Preconditions.simpleNotNull(handlerInputType, "The handler " + facade.name() + " input type returned null. " +
                    "If the objective is to allow any type, this method should return \"GenericType#of(Object.class)\".");
            Preconditions.simpleNotNull(handlerOutputType, "The handler " + facade.name() + " output type returned null. " +
                    "If the objective is to allow any type, this method should return \"GenericType#of(Object.class)\".");


            if (!handlerOutputType.isAssignableFrom(outType)) {
                Logger.debug("The output type of " + facade.name() + " is not assignable from output type provided. " +
                        "The handler output type is: " + handlerOutputType + "; The output type provided is: " + outType);
                continue;
            }

            if (!handlerInputType.isAssignableFrom(inType)) {
                Logger.debug("The input type of " + facade.name() + " is not assignable from input type provided. " +
                        "The handler input type is: " + handlerInputType + "; The input type provided is: " + inType);
                continue;
            }

            handlers.add((TranslatorHandlerFacade<Object, Object>) facade);
        }

        return handlers;
    }
}

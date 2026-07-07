package me.tr.jgot.translator.handlers.impls.rawObject;

import me.tr.jgot.beans.components.fields.GenericField;
import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.results.TypedResult;
import me.tr.jgot.deserializer.DeserializerTask;
import me.tr.jgot.deserializer.handlers.DeserializerHandler;
import me.tr.jgot.deserializer.handlers.DeserializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.impls.rawObject.fieldsRetriever.TaskFieldsRetriever;
import me.tr.jgot.translator.handlers.scopes.Scope;
import me.tr.jgot.utility.Logger;

import java.util.Map;

public final class RawObjectDeserializerHandler extends DeserializerHandler<Map<String, Object>, Object> {
    private final TaskFieldsRetriever retriever;

    private RawObjectDeserializerHandler(DeserializerTask<Map<String, Object>, Object> task) {
        super(task);
        this.retriever = new TaskFieldsRetriever(task);
    }

    @Override
    public void handle() {
        final Map<String, Object> taskObject = getTask().getObject();
        final RawObject rawObject = RawObject.of(taskObject);
        final Object instance = getTask().newInstance(taskObject);

        for (GenericField field : retriever.getFields(instance)) {
            final String fName = field.getName();
            final GenericType<?> outType = field.getType();
            final Object rawValue = rawObject.get(fName);

            Logger.debug("Retrieving value for key " + fName + " in raw object " + rawObject);

            getTask().translate(rawValue, field, outType,
                    new TypedResult<>((newValue) -> field.setter().set(newValue)),
                    rawObject);
        }

        getTask().complete(instance);
    }

    @Override
    public TranslatorHandlerFacade<Map<String, Object>, Object> getFacade() {
        return RawObjectDeserializerHandlerFacade.getInstance();
    }

    public static class RawObjectDeserializerHandlerFacade implements DeserializerHandlerFacade<Map<String, Object>, Object> {
        private RawObjectDeserializerHandlerFacade() {
        }

        private record Holder() {
            private static final RawObjectDeserializerHandlerFacade INSTANCE = new RawObjectDeserializerHandlerFacade();
        }

        public static RawObjectDeserializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public DeserializerHandler<Map<String, Object>, Object> newHandler(DeserializerTask<Map<String, Object>, Object> task) {
            return new RawObjectDeserializerHandler(task);
        }

        @Override
        public boolean canHandle(DeserializerTask<Map<String, Object>, Object> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

        public int priority() {
            // Run this handler has last.
            return Integer.MIN_VALUE;
        }
    }
}

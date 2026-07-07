package me.tr.jgot.translator.handlers.impls.rawObject;

import me.tr.jgot.beans.components.fields.GenericField;
import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.results.ImmutableTypedResult;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.impls.rawObject.fieldsRetriever.TaskFieldsRetriever;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.List;
import java.util.Map;

public final class RawObjectSerializerHandler extends SerializerHandler<Object, Map<String, Object>> {
    private final TaskFieldsRetriever retriever;
    private final RawObject rawObject;
    private final OnDuplicateStrategy onDuplicateStrategy;

    private RawObjectSerializerHandler(SerializerTask<Object, Map<String, Object>> task) {
        super(task);
        this.retriever = new TaskFieldsRetriever(task);
        this.rawObject = RawObject.empty();
        this.onDuplicateStrategy = task.getTranslatorOptions().ON_DUPLICATE_STRATEGY_IN_RAW_OBJECT.get();
    }

    @Override
    public void handle() {
        List<GenericField> fields = retriever.getTaskObjectFields();

        for (GenericField field : fields) {
            final String fName = field.getName();
            final Object fValue = field.getValue();

            getTask().translate(fValue, field, GenericType.OBJECT,
                    new ImmutableTypedResult<>((newValue) -> rawObject.insert(fName, newValue, onDuplicateStrategy)),
                    rawObject);
        }

        getTask().complete(rawObject.internalMap);
    }

    @Override
    public TranslatorHandlerFacade<Object, Map<String, Object>> getFacade() {
        return RawObjectSerializerHandlerFacade.getInstance();
    }

    public static class RawObjectSerializerHandlerFacade implements SerializerHandlerFacade<Object, Map<String, Object>> {
        private RawObjectSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final RawObjectSerializerHandlerFacade INSTANCE = new RawObjectSerializerHandlerFacade();
        }

        public static RawObjectSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Object, Map<String, Object>> newHandler(SerializerTask<Object, Map<String, Object>> task) {
            return new RawObjectSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Object, Map<String, Object>> task) {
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

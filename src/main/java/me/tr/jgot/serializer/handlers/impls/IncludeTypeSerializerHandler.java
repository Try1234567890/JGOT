package me.tr.jgot.serializer.handlers.impls;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.HashMap;
import java.util.Map;

public class IncludeTypeSerializerHandler extends SerializerHandler<Object, Map<String, Object>> {
    public static String TYPE_KEY = "_type";
    public static String VALUE_KEY = "value";

    private IncludeTypeSerializerHandler(SerializerTask<Object, Map<String, Object>> task) {
        super(task);
    }

    @Override
    public void handle() {
        Object value = getTask().getObject();

        if (value == null) {
            getTask().complete(null);
            return;
        }

        Map<String, Object> newValue = new HashMap<>(Map.ofEntries(
                Map.entry(TYPE_KEY, value.getClass().getName()),
                Map.entry(VALUE_KEY, value)
        ));

        getTask().complete(newValue);
    }

    @Override
    public TranslatorHandlerFacade<Object, Map<String, Object>> getFacade() {
        return IncludeTypeSerializerHandlerFacade.getInstance();
    }

    public static class IncludeTypeSerializerHandlerFacade implements SerializerHandlerFacade<Object, Map<String, Object>> {
        private IncludeTypeSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final IncludeTypeSerializerHandlerFacade INSTANCE = new IncludeTypeSerializerHandlerFacade();
        }

        public static IncludeTypeSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Object, Map<String, Object>> newHandler(SerializerTask<Object, Map<String, Object>> task) {
            return new IncludeTypeSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Object, Map<String, Object>> task) {
            return task.getTranslatorOptions().INCLUDE_TYPE_REFERENCE_INTO_RAW_OBJECT.get();
        }

        @Override
        public Scope getScope() {
            return Scope.MUTATION;
        }
    }
}

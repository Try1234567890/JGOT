package me.tr.jgot.serializer.handlers.impls.utils;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class PropertiesSerializerHandler extends SerializerHandler<Properties, Map<String, Object>> {

    private PropertiesSerializerHandler(SerializerTask<Properties, Map<String, Object>> task) {
        super(task);
    }


    @Override
    public void handle() {
        Map<String, Object> result = new HashMap<>();
        Properties properties = getObject();
        properties.forEach((key, value) -> result.put((String) key, value));
        complete(result);
    }

    @Override
    public PropertiesSerializerHandlerFacade getFacade() {
        return PropertiesSerializerHandlerFacade.getInstance();
    }


    public static class PropertiesSerializerHandlerFacade implements SerializerHandlerFacade<Properties, Map<String, Object>> {
        private PropertiesSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final PropertiesSerializerHandlerFacade INSTANCE = new PropertiesSerializerHandlerFacade();
        }

        public static PropertiesSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Properties, Map<String, Object>> newHandler(SerializerTask<Properties, Map<String, Object>> task) {
            return new PropertiesSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Properties, Map<String, Object>> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

        @Override
        public int priority() {
            return SerializerHandlerFacade.super.priority();
        }
    }
}
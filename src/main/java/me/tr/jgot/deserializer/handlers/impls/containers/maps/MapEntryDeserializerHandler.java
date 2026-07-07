package me.tr.jgot.deserializer.handlers.impls.containers.maps;

import me.tr.jgot.deserializer.DeserializerTask;
import me.tr.jgot.deserializer.handlers.DeserializerHandler;
import me.tr.jgot.deserializer.handlers.DeserializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.Map;

public class MapEntryDeserializerHandler extends DeserializerHandler<Map.Entry<Object, Object>, Map.Entry<Object, Object>> {

    private MapEntryDeserializerHandler(DeserializerTask<Map.Entry<Object, Object>, Map.Entry<Object, Object>> task) {
        super(task);
    }


    @Override
    public void handle() {


    }

    @Override
    public MapEntryDeserializerHandlerFacade getFacade() {
        return MapEntryDeserializerHandlerFacade.getInstance();
    }


    public static class MapEntryDeserializerHandlerFacade implements DeserializerHandlerFacade<Map.Entry<Object, Object>, Map.Entry<Object, Object>> {
        private MapEntryDeserializerHandlerFacade() {
        }

        private record Holder() {
            private static final MapEntryDeserializerHandlerFacade INSTANCE = new MapEntryDeserializerHandlerFacade();
        }

        public static MapEntryDeserializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public DeserializerHandler<Map.Entry<Object, Object>, Map.Entry<Object, Object>> newHandler(DeserializerTask<Map.Entry<Object, Object>, Map.Entry<Object, Object>> task) {
            return new MapEntryDeserializerHandler(task);
        }

        @Override
        public boolean canHandle(DeserializerTask<Map.Entry<Object, Object>, Map.Entry<Object, Object>> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

        @Override
        public int priority() {
            return DeserializerHandlerFacade.super.priority();
        }
    }
}
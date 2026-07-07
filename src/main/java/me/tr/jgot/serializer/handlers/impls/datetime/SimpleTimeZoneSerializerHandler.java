package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.annotations.translators.handlers.include.Complete;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.HashMap;
import java.util.Map;
import java.util.SimpleTimeZone;

public class SimpleTimeZoneSerializerHandler extends SerializerHandler<SimpleTimeZone, Map<String, Object>> {

    private SimpleTimeZoneSerializerHandler(SerializerTask<SimpleTimeZone, Map<String, Object>> task) {
        super(task);
    }


    @Override
    public void handle() {
        SimpleTimeZone timeZone = getObject();

        // TODO: Should we serialize the map values too?
        Map<String, Object> result = new HashMap<>(
                Map.ofEntries(
                        Map.entry("ID", timeZone.getID()),
                        Map.entry("RawOffset", timeZone.getRawOffset()),
                        Map.entry("DSTSavings", timeZone.getDSTSavings())
                )
        );
        complete(result);
    }

    @Override
    public SimpleTimeZoneSerializerHandlerFacade getFacade() {
        return SimpleTimeZoneSerializerHandlerFacade.getInstance();
    }


    public static class SimpleTimeZoneSerializerHandlerFacade implements SerializerHandlerFacade<SimpleTimeZone, Map<String, Object>> {
        private SimpleTimeZoneSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final SimpleTimeZoneSerializerHandlerFacade INSTANCE = new SimpleTimeZoneSerializerHandlerFacade();
        }

        public static SimpleTimeZoneSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<SimpleTimeZone, Map<String, Object>> newHandler(SerializerTask<SimpleTimeZone, Map<String, Object>> task) {
            return new SimpleTimeZoneSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<SimpleTimeZone, Map<String, Object>> task) {
            return task.getSource().isAnnotationAssignable(Complete.class) != null;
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
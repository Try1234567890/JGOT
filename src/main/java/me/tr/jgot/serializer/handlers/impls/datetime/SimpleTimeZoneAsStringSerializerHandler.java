package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.SimpleTimeZone;

public class SimpleTimeZoneAsStringSerializerHandler extends SerializerHandler<SimpleTimeZone, String> {

    private SimpleTimeZoneAsStringSerializerHandler(SerializerTask<SimpleTimeZone, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        String id = getObject().getID();
        complete(id);
    }

    @Override
    public SimpleTimeZoneAsStringSerializerHandlerFacade getFacade() {
        return SimpleTimeZoneAsStringSerializerHandlerFacade.getInstance();
    }


    public static class SimpleTimeZoneAsStringSerializerHandlerFacade implements SerializerHandlerFacade<SimpleTimeZone, String> {
        private SimpleTimeZoneAsStringSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final SimpleTimeZoneAsStringSerializerHandlerFacade INSTANCE = new SimpleTimeZoneAsStringSerializerHandlerFacade();
        }

        public static SimpleTimeZoneAsStringSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<SimpleTimeZone, String> newHandler(SerializerTask<SimpleTimeZone, String> task) {
            return new SimpleTimeZoneAsStringSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<SimpleTimeZone, String> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

        @Override
        public int priority() {
            return -1;
        }
    }
}
package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.TimeZone;

public class TimeZoneSerializerHandler extends SerializerHandler<TimeZone, String> {

    private TimeZoneSerializerHandler(SerializerTask<TimeZone, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        TimeZone zone = getTask().getObject();
        complete(zone.getID());
    }

    @Override
    public TimeZoneSerializerHandlerFacade getFacade() {
        return TimeZoneSerializerHandlerFacade.getInstance();
    }


    public static class TimeZoneSerializerHandlerFacade implements SerializerHandlerFacade<TimeZone, String> {
        private TimeZoneSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final TimeZoneSerializerHandlerFacade INSTANCE = new TimeZoneSerializerHandlerFacade();
        }

        public static TimeZoneSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<TimeZone, String> newHandler(SerializerTask<TimeZone, String> task) {
            return new TimeZoneSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<TimeZone, String> task) {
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
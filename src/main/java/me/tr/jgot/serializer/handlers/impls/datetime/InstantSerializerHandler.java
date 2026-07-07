package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.time.Instant;
import java.time.format.DateTimeFormatter;

public class InstantSerializerHandler extends DatetimeSerializerHandler<Instant> {

    protected InstantSerializerHandler(SerializerTask<Instant, Object> task) {
        super(task, true, DateTimeFormatter.ISO_INSTANT::toString);
    }

    @Override
    public void handleWithFormat(Instant value) {
        DateTimeFormatter formatter = newDateTimeFormatter();
        String asString = formatter.format(value);
        complete(asString);
    }

    @Override
    protected long getEpochMillis(Instant value) {
        return value.toEpochMilli();
    }

    @Override
    public TranslatorHandlerFacade<Instant, Object> getFacade() {
        return InstantSerializerHandlerFacade.getInstance();
    }


    public static class InstantSerializerHandlerFacade implements SerializerHandlerFacade<Instant, Object> {
        private InstantSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final InstantSerializerHandlerFacade INSTANCE = new InstantSerializerHandlerFacade();
        }

        public static InstantSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Instant, Object> newHandler(SerializerTask<Instant, Object> task) {
            return new InstantSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Instant, Object> task) {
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
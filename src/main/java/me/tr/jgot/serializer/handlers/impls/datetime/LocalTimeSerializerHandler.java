package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class LocalTimeSerializerHandler extends DatetimeSerializerHandler<LocalTime> {
    protected LocalTimeSerializerHandler(SerializerTask<LocalTime, Object> task) {
        super(task, DateTimeFormatter.ISO_LOCAL_TIME::toString);
    }

    @Override
    public void handleWithFormat(LocalTime value) {
        DateTimeFormatter formatter = newDateTimeFormatter();
        String asString = formatter.format(value);
        complete(asString);
    }

    @Override
    protected long getEpochMillis(LocalTime value) {
        throw new UnsupportedOperationException();
    }

    @Override
    public TranslatorHandlerFacade<LocalTime, Object> getFacade() {
        return LocalTimeSerializerHandlerFacade.getInstance();
    }

    public static class LocalTimeSerializerHandlerFacade implements SerializerHandlerFacade<LocalTime, Object> {
        private LocalTimeSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final LocalTimeSerializerHandlerFacade INSTANCE = new LocalTimeSerializerHandlerFacade();
        }

        public static LocalTimeSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<LocalTime, Object> newHandler(SerializerTask<LocalTime, Object> task) {
            return new LocalTimeSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<LocalTime, Object> task) {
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

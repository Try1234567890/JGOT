package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class LocalDateSerializerHandler extends DatetimeSerializerHandler<LocalDate> {
    protected LocalDateSerializerHandler(SerializerTask<LocalDate, Object> task) {
        super(task, DateTimeFormatter.ISO_LOCAL_DATE::toString);
    }

    @Override
    public void handleWithFormat(LocalDate value) {
        DateTimeFormatter formatter = newDateTimeFormatter();
        String asString = formatter.format(value);
        complete(asString);
    }

    @Override
    protected long getEpochMillis(LocalDate value) {
        throw new UnsupportedOperationException();
    }

    @Override
    public TranslatorHandlerFacade<LocalDate, Object> getFacade() {
        return LocalDateSerializerHandlerFacade.getInstance();
    }

    public static class LocalDateSerializerHandlerFacade implements SerializerHandlerFacade<LocalDate, Object> {
        private LocalDateSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final LocalDateSerializerHandlerFacade INSTANCE = new LocalDateSerializerHandlerFacade();
        }

        public static LocalDateSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<LocalDate, Object> newHandler(SerializerTask<LocalDate, Object> task) {
            return new LocalDateSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<LocalDate, Object> task) {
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

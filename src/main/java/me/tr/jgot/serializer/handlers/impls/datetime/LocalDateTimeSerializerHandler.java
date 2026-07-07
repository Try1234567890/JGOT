package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class LocalDateTimeSerializerHandler extends DatetimeSerializerHandler<LocalDateTime> {
    private final Instant instant;

    protected LocalDateTimeSerializerHandler(SerializerTask<LocalDateTime, Object> task) {
        super(task, true, DateTimeFormatter.ISO_LOCAL_DATE_TIME::toString);
        this.instant = task.getObject().atZone(ZoneId.systemDefault()).toInstant();
    }

    @Override
    public void handleWithFormat(LocalDateTime value) {
        DateTimeFormatter formatter = newDateTimeFormatter();
        String asString = formatter.format(value);
        complete(asString);
    }

    @Override
    protected long getEpochMillis(LocalDateTime value) {
        return instant.toEpochMilli();
    }

    @Override
    public TranslatorHandlerFacade<LocalDateTime, Object> getFacade() {
        return LocalDateTimeSerializerHandlerFacade.getInstance();
    }


    public static class LocalDateTimeSerializerHandlerFacade implements SerializerHandlerFacade<LocalDateTime, Object> {
        private LocalDateTimeSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final LocalDateTimeSerializerHandlerFacade INSTANCE = new LocalDateTimeSerializerHandlerFacade();
        }

        public static LocalDateTimeSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<LocalDateTime, Object> newHandler(SerializerTask<LocalDateTime, Object> task) {
            return new LocalDateTimeSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<LocalDateTime, Object> task) {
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
package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

public class OffsetDateTimeSerializerHandler extends DatetimeSerializerHandler<OffsetDateTime> {
    private final Instant instant;

    protected OffsetDateTimeSerializerHandler(SerializerTask<OffsetDateTime, Object> task) {
        super(task, true, DateTimeFormatter.ISO_OFFSET_DATE_TIME::toString);
        this.instant = task.getObject().toInstant();
    }

    @Override
    public void handleWithFormat(OffsetDateTime value) {
        DateTimeFormatter formatter = newDateTimeFormatter();
        String asString = formatter.format(value);
        complete(asString);
    }

    @Override
    protected long getEpochMillis(OffsetDateTime value) {
        return instant.toEpochMilli();
    }

    @Override
    public TranslatorHandlerFacade<OffsetDateTime, Object> getFacade() {
        return OffsetDateTimeSerializerHandlerFacade.getInstance();
    }


    public static class OffsetDateTimeSerializerHandlerFacade implements SerializerHandlerFacade<OffsetDateTime, Object> {
        private OffsetDateTimeSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final OffsetDateTimeSerializerHandlerFacade INSTANCE = new OffsetDateTimeSerializerHandlerFacade();
        }

        public static OffsetDateTimeSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<OffsetDateTime, Object> newHandler(SerializerTask<OffsetDateTime, Object> task) {
            return new OffsetDateTimeSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<OffsetDateTime, Object> task) {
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
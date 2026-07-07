package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class ZonedDateTimeSerializerHandler extends DatetimeSerializerHandler<ZonedDateTime> {
    private final Instant instant;

    protected ZonedDateTimeSerializerHandler(SerializerTask<ZonedDateTime, Object> task) {
        super(task, true, DateTimeFormatter.ISO_ZONED_DATE_TIME::toString);
        this.instant = task.getObject().toInstant();
    }

    @Override
    public void handleWithFormat(ZonedDateTime value) {
        DateTimeFormatter formatter = newDateTimeFormatter();
        String asString = formatter.format(value);
        complete(asString);
    }

    @Override
    protected long getEpochMillis(ZonedDateTime value) {
        return instant.toEpochMilli();
    }

    @Override
    public TranslatorHandlerFacade<ZonedDateTime, Object> getFacade() {
        return ZonedDateTimeSerializerHandlerFacade.getInstance();
    }


    public static class ZonedDateTimeSerializerHandlerFacade implements SerializerHandlerFacade<ZonedDateTime, Object> {
        private ZonedDateTimeSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final ZonedDateTimeSerializerHandlerFacade INSTANCE = new ZonedDateTimeSerializerHandlerFacade();
        }

        public static ZonedDateTimeSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<ZonedDateTime, Object> newHandler(SerializerTask<ZonedDateTime, Object> task) {
            return new ZonedDateTimeSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<ZonedDateTime, Object> task) {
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
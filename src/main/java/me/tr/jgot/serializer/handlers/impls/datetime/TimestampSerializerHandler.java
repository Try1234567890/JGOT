package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.sql.Timestamp;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

public class TimestampSerializerHandler extends DatetimeSerializerHandler<Timestamp> {
    private final Instant instant;

    protected TimestampSerializerHandler(SerializerTask<Timestamp, Object> task) {
        super(task, true, () -> "yyyy-mm-dd hh:mm:ss[.fffffffff]");
        this.instant = task.getObject().toInstant();
    }

    @Override
    public void handleWithFormat(Timestamp value) {
        DateTimeFormatter formatter = newDateTimeFormatter();
        String asString = formatter.format(instant);
        complete(asString);
    }

    @Override
    public void handleAsEpochNanos(Timestamp value) {
        long epochNanos = (value.getTime() * 1_000_000L) + value.getNanos() % 1_000_000L;
        complete(epochNanos);
    }

    @Override
    protected long getEpochMillis(Timestamp value) {
        return value.getTime();
    }

    @Override
    public TranslatorHandlerFacade<Timestamp, Object> getFacade() {
        return TimestampSerializerHandlerFacade.getInstance();
    }

    public static class TimestampSerializerHandlerFacade implements SerializerHandlerFacade<Timestamp, Object> {
        private TimestampSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final TimestampSerializerHandlerFacade INSTANCE = new TimestampSerializerHandlerFacade();
        }

        public static TimestampSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Timestamp, Object> newHandler(SerializerTask<Timestamp, Object> task) {
            return new TimestampSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Timestamp, Object> task) {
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

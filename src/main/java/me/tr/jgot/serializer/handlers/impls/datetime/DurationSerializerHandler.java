package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.time.Duration;

public class DurationSerializerHandler extends DatetimeSerializerHandler<Duration> {

    protected DurationSerializerHandler(SerializerTask<Duration, Object> task) {
        super(task, true, () -> "");
    }

    @Override
    public void handleWithFormat(Duration value) {
        String asString = value.toString();
        complete(asString);
    }

    @Override
    protected long getEpochMillis(Duration value) {
        return value.toMillis();
    }

    @Override
    public void handleAsEpochMillis(Duration value) {
        long epochMillis = value.toMillis();
        complete(epochMillis);
    }

    @Override
    public void handleAsEpochNanos(Duration value) {
        long epochNanos = value.toNanos();
        complete(epochNanos);
    }

    @Override
    public void handleAsEpochSeconds(Duration value) {
        long epochSeconds = value.toSeconds();
        complete(epochSeconds);
    }

    @Override
    public TranslatorHandlerFacade<Duration, Object> getFacade() {
        return DurationSerializerHandlerFacade.getInstance();
    }


    public static class DurationSerializerHandlerFacade implements SerializerHandlerFacade<Duration, Object> {
        private DurationSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final DurationSerializerHandlerFacade INSTANCE = new DurationSerializerHandlerFacade();
        }

        public static DurationSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Duration, Object> newHandler(SerializerTask<Duration, Object> task) {
            return new DurationSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Duration, Object> task) {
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
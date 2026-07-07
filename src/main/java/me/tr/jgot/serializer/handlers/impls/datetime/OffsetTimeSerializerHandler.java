package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.time.OffsetTime;
import java.time.format.DateTimeFormatter;

public class OffsetTimeSerializerHandler extends DatetimeSerializerHandler<OffsetTime> {

    protected OffsetTimeSerializerHandler(SerializerTask<OffsetTime, Object> task) {
        super(task, DateTimeFormatter.ISO_OFFSET_TIME::toString);
    }

    @Override
    public void handleWithFormat(OffsetTime value) {
        DateTimeFormatter formatter = newDateTimeFormatter();
        String asString = formatter.format(value);
        complete(asString);
    }

    @Override
    protected long getEpochMillis(OffsetTime value) {
        throw new UnsupportedOperationException();
    }

    @Override
    public TranslatorHandlerFacade<OffsetTime, Object> getFacade() {
        return OffsetTimeSerializerHandlerFacade.getInstance();
    }

    public static class OffsetTimeSerializerHandlerFacade implements SerializerHandlerFacade<OffsetTime, Object> {
        private OffsetTimeSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final OffsetTimeSerializerHandlerFacade INSTANCE = new OffsetTimeSerializerHandlerFacade();
        }

        public static OffsetTimeSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<OffsetTime, Object> newHandler(SerializerTask<OffsetTime, Object> task) {
            return new OffsetTimeSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<OffsetTime, Object> task) {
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
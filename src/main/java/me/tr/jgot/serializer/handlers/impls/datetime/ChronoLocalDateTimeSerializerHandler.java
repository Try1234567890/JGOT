package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.time.Instant;
import java.time.ZoneId;
import java.time.chrono.ChronoLocalDateTime;
import java.time.format.DateTimeFormatter;

public class ChronoLocalDateTimeSerializerHandler extends DatetimeSerializerHandler<ChronoLocalDateTime<?>> {
    private final Instant instant;

    protected ChronoLocalDateTimeSerializerHandler(SerializerTask<ChronoLocalDateTime<?>, Object> task) {
        super(task, true, DateTimeFormatter.ISO_LOCAL_DATE_TIME::toString);
        this.instant = task.getObject().atZone(ZoneId.systemDefault()).toInstant();
    }

    @Override
    public void handleWithFormat(ChronoLocalDateTime<?> value) {
        DateTimeFormatter formatter = newDateTimeFormatter();
        String asString = formatter.format(value);
        complete(asString);
    }

    @Override
    protected long getEpochMillis(ChronoLocalDateTime<?> value) {
        return instant.toEpochMilli();
    }

    @Override
    public TranslatorHandlerFacade<ChronoLocalDateTime<?>, Object> getFacade() {
        return ChronoLocalDateTimeSerializerHandlerFacade.getInstance();
    }


    public static class ChronoLocalDateTimeSerializerHandlerFacade implements SerializerHandlerFacade<ChronoLocalDateTime<?>, Object> {
        private ChronoLocalDateTimeSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final ChronoLocalDateTimeSerializerHandlerFacade INSTANCE = new ChronoLocalDateTimeSerializerHandlerFacade();
        }

        public static ChronoLocalDateTimeSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<ChronoLocalDateTime<?>, Object> newHandler(SerializerTask<ChronoLocalDateTime<?>, Object> task) {
            return new ChronoLocalDateTimeSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<ChronoLocalDateTime<?>, Object> task) {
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
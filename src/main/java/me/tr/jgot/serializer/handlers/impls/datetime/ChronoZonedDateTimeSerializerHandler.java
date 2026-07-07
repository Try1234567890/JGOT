package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.time.Instant;
import java.time.chrono.ChronoZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

public class ChronoZonedDateTimeSerializerHandler extends DatetimeSerializerHandler<ChronoZonedDateTime<?>> {
    private final Instant instant;

    protected ChronoZonedDateTimeSerializerHandler(SerializerTask<ChronoZonedDateTime<?>, Object> task) {
        super(task, true, DateTimeFormatter.ISO_ZONED_DATE_TIME::toString);
        this.instant = task.getObject().toInstant();
    }

    @Override
    public void handleWithFormat(ChronoZonedDateTime<?> value) {
        DateTimeFormatter formatter = newDateTimeFormatter();
        String asString = formatter.format(value);

        Map<String, Object> result = new HashMap<>(
                Map.ofEntries(
                        Map.entry("ID", value.getChronology().getId()),
                        Map.entry("Date", asString)
                )
        );

        complete(result);
    }

    @Override
    protected long getEpochMillis(ChronoZonedDateTime<?> value) {
        return instant.toEpochMilli();
    }

    @Override
    public TranslatorHandlerFacade<ChronoZonedDateTime<?>, Object> getFacade() {
        return ChronoZonedDateTimeSerializerHandlerFacade.getInstance();
    }


    public static class ChronoZonedDateTimeSerializerHandlerFacade implements SerializerHandlerFacade<ChronoZonedDateTime<?>, Object> {
        private ChronoZonedDateTimeSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final ChronoZonedDateTimeSerializerHandlerFacade INSTANCE = new ChronoZonedDateTimeSerializerHandlerFacade();
        }

        public static ChronoZonedDateTimeSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<ChronoZonedDateTime<?>, Object> newHandler(SerializerTask<ChronoZonedDateTime<?>, Object> task) {
            return new ChronoZonedDateTimeSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<ChronoZonedDateTime<?>, Object> task) {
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
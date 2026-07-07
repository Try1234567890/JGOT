package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.time.chrono.ChronoLocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

public class ChronoLocalDateSerializerHandler extends DatetimeSerializerHandler<ChronoLocalDate> {

    protected ChronoLocalDateSerializerHandler(SerializerTask<ChronoLocalDate, Object> task) {
        super(task, DateTimeFormatter.ISO_LOCAL_DATE::toString);
    }

    @Override
    public void handleWithFormat(ChronoLocalDate value) {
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
    protected long getEpochMillis(ChronoLocalDate value) {
        throw new UnsupportedOperationException();
    }

    @Override
    public TranslatorHandlerFacade<ChronoLocalDate, Object> getFacade() {
        return ChronoLocalDateSerializerHandlerFacade.getInstance();
    }

    public static class ChronoLocalDateSerializerHandlerFacade implements SerializerHandlerFacade<ChronoLocalDate, Object> {
        private ChronoLocalDateSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final ChronoLocalDateSerializerHandlerFacade INSTANCE = new ChronoLocalDateSerializerHandlerFacade();
        }

        public static ChronoLocalDateSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<ChronoLocalDate, Object> newHandler(SerializerTask<ChronoLocalDate, Object> task) {
            return new ChronoLocalDateSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<ChronoLocalDate, Object> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

        @Override
        public int priority() {
            return -1;
        }
    }
}

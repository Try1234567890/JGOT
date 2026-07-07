package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.time.chrono.ChronoPeriod;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;

public class ChronoPeriodSerializerHandler extends SerializerHandler<ChronoPeriod, Map<String, Object>> {

    private ChronoPeriodSerializerHandler(SerializerTask<ChronoPeriod, Map<String, Object>> task) {
        super(task);
    }


    @Override
    public void handle() {
        Map<String, Object> result = new HashMap<>(
                Map.ofEntries(
                        Map.entry("ID", getObject().getChronology().getId()),
                        Map.entry("Years", getObject().get(ChronoUnit.YEARS)),
                        Map.entry("Months", getObject().get(ChronoUnit.MONTHS)),
                        Map.entry("Days", getObject().get(ChronoUnit.DAYS))
                )
        );
        complete(result);
    }

    @Override
    public ChronoPeriodSerializerHandlerFacade getFacade() {
        return ChronoPeriodSerializerHandlerFacade.getInstance();
    }


    public static class ChronoPeriodSerializerHandlerFacade implements SerializerHandlerFacade<ChronoPeriod, Map<String, Object>> {
        private ChronoPeriodSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final ChronoPeriodSerializerHandlerFacade INSTANCE = new ChronoPeriodSerializerHandlerFacade();
        }

        public static ChronoPeriodSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<ChronoPeriod, Map<String, Object>> newHandler(SerializerTask<ChronoPeriod, Map<String, Object>> task) {
            return new ChronoPeriodSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<ChronoPeriod, Map<String, Object>> task) {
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
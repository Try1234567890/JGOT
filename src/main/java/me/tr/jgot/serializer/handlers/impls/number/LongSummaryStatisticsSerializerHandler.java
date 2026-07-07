package me.tr.jgot.serializer.handlers.impls.number;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.HashMap;
import java.util.LongSummaryStatistics;
import java.util.Map;

public class LongSummaryStatisticsSerializerHandler extends SerializerHandler<LongSummaryStatistics, Map<String, Number>> {

    private LongSummaryStatisticsSerializerHandler(SerializerTask<LongSummaryStatistics, Map<String, Number>> task) {
        super(task);
    }


    @Override
    public void handle() {
        LongSummaryStatistics statistics = getObject();

        Map<String, Number> result = new HashMap<>(
                Map.ofEntries(
                        Map.entry("Count", statistics.getCount()),
                        Map.entry("Sum", statistics.getSum()),
                        Map.entry("Min", statistics.getMin()),
                        Map.entry("Max", statistics.getMax())
                )
        );

        complete(result);
    }

    @Override
    public LongSummaryStatisticsSerializerHandlerFacade getFacade() {
        return LongSummaryStatisticsSerializerHandlerFacade.getInstance();
    }


    public static class LongSummaryStatisticsSerializerHandlerFacade implements SerializerHandlerFacade<LongSummaryStatistics, Map<String, Number>> {
        private LongSummaryStatisticsSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final LongSummaryStatisticsSerializerHandlerFacade INSTANCE = new LongSummaryStatisticsSerializerHandlerFacade();
        }

        public static LongSummaryStatisticsSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<LongSummaryStatistics, Map<String, Number>> newHandler(SerializerTask<LongSummaryStatistics, Map<String, Number>> task) {
            return new LongSummaryStatisticsSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<LongSummaryStatistics, Map<String, Number>> task) {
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
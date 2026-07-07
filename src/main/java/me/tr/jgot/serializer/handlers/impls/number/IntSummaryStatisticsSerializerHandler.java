package me.tr.jgot.serializer.handlers.impls.number;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.HashMap;
import java.util.IntSummaryStatistics;
import java.util.Map;

public class IntSummaryStatisticsSerializerHandler extends SerializerHandler<IntSummaryStatistics, Map<String, Number>> {

    private IntSummaryStatisticsSerializerHandler(SerializerTask<IntSummaryStatistics, Map<String, Number>> task) {
        super(task);
    }


    @Override
    public void handle() {
        IntSummaryStatistics statistics = getObject();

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
    public IntSummaryStatisticsSerializerHandlerFacade getFacade() {
        return IntSummaryStatisticsSerializerHandlerFacade.getInstance();
    }


    public static class IntSummaryStatisticsSerializerHandlerFacade implements SerializerHandlerFacade<IntSummaryStatistics, Map<String, Number>> {
        private IntSummaryStatisticsSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final IntSummaryStatisticsSerializerHandlerFacade INSTANCE = new IntSummaryStatisticsSerializerHandlerFacade();
        }

        public static IntSummaryStatisticsSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<IntSummaryStatistics, Map<String, Number>> newHandler(SerializerTask<IntSummaryStatistics, Map<String, Number>> task) {
            return new IntSummaryStatisticsSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<IntSummaryStatistics, Map<String, Number>> task) {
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
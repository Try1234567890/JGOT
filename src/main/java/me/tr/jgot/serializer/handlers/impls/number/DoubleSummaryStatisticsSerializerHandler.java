package me.tr.jgot.serializer.handlers.impls.number;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.DoubleSummaryStatistics;
import java.util.HashMap;
import java.util.Map;

public class DoubleSummaryStatisticsSerializerHandler extends SerializerHandler<DoubleSummaryStatistics, Map<String, Number>> {

    private DoubleSummaryStatisticsSerializerHandler(SerializerTask<DoubleSummaryStatistics, Map<String, Number>> task) {
        super(task);
    }


    @Override
    public void handle() {
        DoubleSummaryStatistics statistics = getObject();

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
    public DoubleSummaryStatisticsSerializerHandlerFacade getFacade() {
        return DoubleSummaryStatisticsSerializerHandlerFacade.getInstance();
    }


    public static class DoubleSummaryStatisticsSerializerHandlerFacade implements SerializerHandlerFacade<DoubleSummaryStatistics, Map<String, Number>> {
        private DoubleSummaryStatisticsSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final DoubleSummaryStatisticsSerializerHandlerFacade INSTANCE = new DoubleSummaryStatisticsSerializerHandlerFacade();
        }

        public static DoubleSummaryStatisticsSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<DoubleSummaryStatistics, Map<String, Number>> newHandler(SerializerTask<DoubleSummaryStatistics, Map<String, Number>> task) {
            return new DoubleSummaryStatisticsSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<DoubleSummaryStatistics, Map<String, Number>> task) {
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
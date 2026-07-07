package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.time.DayOfWeek;

public class DayOfWeekAsIntSerializerHandler extends SerializerHandler<DayOfWeek, Integer> {

    private DayOfWeekAsIntSerializerHandler(SerializerTask<DayOfWeek, Integer> task) {
        super(task);
    }


    @Override
    public void handle() {
        int value = getObject().getValue();
        complete(value);
    }

    @Override
    public DayOfWeekAsIntSerializerHandlerFacade getFacade() {
        return DayOfWeekAsIntSerializerHandlerFacade.getInstance();
    }


    public static class DayOfWeekAsIntSerializerHandlerFacade implements SerializerHandlerFacade<DayOfWeek, Integer> {
        private DayOfWeekAsIntSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final DayOfWeekAsIntSerializerHandlerFacade INSTANCE = new DayOfWeekAsIntSerializerHandlerFacade();
        }

        public static DayOfWeekAsIntSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<DayOfWeek, Integer> newHandler(SerializerTask<DayOfWeek, Integer> task) {
            return new DayOfWeekAsIntSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<DayOfWeek, Integer> task) {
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
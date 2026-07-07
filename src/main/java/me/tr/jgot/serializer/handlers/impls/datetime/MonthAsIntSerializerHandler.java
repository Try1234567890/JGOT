package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.time.Month;

public class MonthAsIntSerializerHandler extends SerializerHandler<Month, Integer> {

    private MonthAsIntSerializerHandler(SerializerTask<Month, Integer> task) {
        super(task);
    }


    @Override
    public void handle() {
        int month = getObject().getValue();
        complete(month);
    }

    @Override
    public MonthAsIntSerializerHandlerFacade getFacade() {
        return MonthAsIntSerializerHandlerFacade.getInstance();
    }


    public static class MonthAsIntSerializerHandlerFacade implements SerializerHandlerFacade<Month, Integer> {
        private MonthAsIntSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final MonthAsIntSerializerHandlerFacade INSTANCE = new MonthAsIntSerializerHandlerFacade();
        }

        public static MonthAsIntSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Month, Integer> newHandler(SerializerTask<Month, Integer> task) {
            return new MonthAsIntSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Month, Integer> task) {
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
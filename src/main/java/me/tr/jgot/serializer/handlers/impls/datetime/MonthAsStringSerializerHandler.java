package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.annotations.translators.handlers.AsString;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.time.Month;

public class MonthAsStringSerializerHandler extends SerializerHandler<Month, String> {

    private MonthAsStringSerializerHandler(SerializerTask<Month, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        String month = getObject().name();
        complete(month);
    }

    @Override
    public MonthAsStringSerializerHandlerFacade getFacade() {
        return MonthAsStringSerializerHandlerFacade.getInstance();
    }


    public static class MonthAsStringSerializerHandlerFacade implements SerializerHandlerFacade<Month, String> {
        private MonthAsStringSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final MonthAsStringSerializerHandlerFacade INSTANCE = new MonthAsStringSerializerHandlerFacade();
        }

        public static MonthAsStringSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Month, String> newHandler(SerializerTask<Month, String> task) {
            return new MonthAsStringSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Month, String> task) {
            return task.getSource().isAnnotationAssignable(AsString.class) != null;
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
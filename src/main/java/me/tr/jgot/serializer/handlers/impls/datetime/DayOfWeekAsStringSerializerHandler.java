package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.annotations.translators.handlers.AsString;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.time.DayOfWeek;

public class DayOfWeekAsStringSerializerHandler extends SerializerHandler<DayOfWeek, String> {

    private DayOfWeekAsStringSerializerHandler(SerializerTask<DayOfWeek, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        String value = getObject().name();
        complete(value);
    }

    @Override
    public DayOfWeekAsStringSerializerHandlerFacade getFacade() {
        return DayOfWeekAsStringSerializerHandlerFacade.getInstance();
    }


    public static class DayOfWeekAsStringSerializerHandlerFacade implements SerializerHandlerFacade<DayOfWeek, String> {
        private DayOfWeekAsStringSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final DayOfWeekAsStringSerializerHandlerFacade INSTANCE = new DayOfWeekAsStringSerializerHandlerFacade();
        }

        public static DayOfWeekAsStringSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<DayOfWeek, String> newHandler(SerializerTask<DayOfWeek, String> task) {
            return new DayOfWeekAsStringSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<DayOfWeek, String> task) {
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
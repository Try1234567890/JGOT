package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.time.MonthDay;
import java.time.format.DateTimeFormatter;

public class MonthDaySerializerHandler extends DatetimeSerializerHandler<MonthDay> {

    protected MonthDaySerializerHandler(SerializerTask<MonthDay, Object> task) {
        super(task, () -> "MM-dd");
    }

    @Override
    public void handleWithFormat(MonthDay value) {
        DateTimeFormatter formatter = newDateTimeFormatter();
        String asString = formatter.format(value);
        complete(asString);
    }

    @Override
    protected long getEpochMillis(MonthDay value) {
        throw new UnsupportedOperationException();
    }


    @Override
    public TranslatorHandlerFacade<MonthDay, Object> getFacade() {
        return MonthDaySerializerHandlerFacade.getInstance();
    }

    public static final class MonthDaySerializerHandlerFacade implements SerializerHandlerFacade<MonthDay, Object> {
        private MonthDaySerializerHandlerFacade() {
        }

        private record Holder() {
            private static final MonthDaySerializerHandlerFacade INSTANCE = new MonthDaySerializerHandlerFacade();
        }

        public static MonthDaySerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<MonthDay, Object> newHandler(SerializerTask<MonthDay, Object> task) {
            return new MonthDaySerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<MonthDay, Object> task) {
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

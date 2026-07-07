package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

public class YearMonthSerializerHandler extends DatetimeSerializerHandler<YearMonth> {

    protected YearMonthSerializerHandler(SerializerTask<YearMonth, Object> task) {
        super(task, () -> "yyyy-dd");
    }

    @Override
    public void handleWithFormat(YearMonth value) {
        DateTimeFormatter formatter = newDateTimeFormatter();
        String asString = formatter.format(value);
        complete(asString);
    }

    @Override
    protected long getEpochMillis(YearMonth value) {
        throw new UnsupportedOperationException("");
    }


    @Override
    public TranslatorHandlerFacade<YearMonth, Object> getFacade() {
        return YearMonthSerializerHandlerFacade.getInstance();
    }

    public static final class YearMonthSerializerHandlerFacade implements SerializerHandlerFacade<YearMonth, Object> {
        private YearMonthSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final YearMonthSerializerHandlerFacade INSTANCE = new YearMonthSerializerHandlerFacade();
        }

        public static YearMonthSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<YearMonth, Object> newHandler(SerializerTask<YearMonth, Object> task) {
            return new YearMonthSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<YearMonth, Object> task) {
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

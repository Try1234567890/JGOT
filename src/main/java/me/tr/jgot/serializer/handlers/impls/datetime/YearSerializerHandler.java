package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.time.Year;
import java.time.format.DateTimeFormatter;

public class YearSerializerHandler extends DatetimeSerializerHandler<Year> {

    protected YearSerializerHandler(SerializerTask<Year, Object> task) {
        super(task, () -> "yyyy");
    }

    @Override
    public void handleWithFormat(Year value) {
        DateTimeFormatter formatter = newDateTimeFormatter();
        String asString = formatter.format(value);
        complete(asString);
    }

    @Override
    protected long getEpochMillis(Year value) {
        throw new UnsupportedOperationException();
    }


    @Override
    public TranslatorHandlerFacade<Year, Object> getFacade() {
        return YearSerializerHandlerFacade.getInstance();
    }

    public static final class YearSerializerHandlerFacade implements SerializerHandlerFacade<Year, Object> {
        private YearSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final YearSerializerHandlerFacade INSTANCE = new YearSerializerHandlerFacade();
        }

        public static YearSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Year, Object> newHandler(SerializerTask<Year, Object> task) {
            return new YearSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Year, Object> task) {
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

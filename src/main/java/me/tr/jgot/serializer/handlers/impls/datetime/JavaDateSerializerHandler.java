package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class JavaDateSerializerHandler extends DatetimeSerializerHandler<Date> {

    private JavaDateSerializerHandler(SerializerTask<Date, Object> task) {
        super(task, true, DateTimeFormatter.ISO_DATE::toString);
    }

    @Override
    public void handleWithFormat(Date value) {
        SimpleDateFormat formatter = newSimpleFormatter();
        String asString = formatter.format(value);
        complete(asString);
    }

    @Override
    protected long getEpochMillis(Date value) {
        return value.getTime();
    }

    @Override
    public JavaDateSerializerHandlerFacade getFacade() {
        return JavaDateSerializerHandlerFacade.getInstance();
    }

    public static class JavaDateSerializerHandlerFacade implements SerializerHandlerFacade<Date, Object> {
        private JavaDateSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final JavaDateSerializerHandlerFacade INSTANCE = new JavaDateSerializerHandlerFacade();
        }

        public static JavaDateSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Date, Object> newHandler(SerializerTask<Date, Object> task) {
            return new JavaDateSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Date, Object> task) {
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
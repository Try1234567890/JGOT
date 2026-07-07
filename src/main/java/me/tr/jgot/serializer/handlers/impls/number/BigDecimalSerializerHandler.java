package me.tr.jgot.serializer.handlers.impls.number;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.math.BigDecimal;

public class BigDecimalSerializerHandler extends SerializerHandler<BigDecimal, String> {

    private BigDecimalSerializerHandler(SerializerTask<BigDecimal, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        String asString = getObject().toString();
        complete(asString);
    }

    @Override
    public BigDecimalSerializerHandlerFacade getFacade() {
        return BigDecimalSerializerHandlerFacade.getInstance();
    }


    public static class BigDecimalSerializerHandlerFacade implements SerializerHandlerFacade<BigDecimal, String> {
        private BigDecimalSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final BigDecimalSerializerHandlerFacade INSTANCE = new BigDecimalSerializerHandlerFacade();
        }

        public static BigDecimalSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<BigDecimal, String> newHandler(SerializerTask<BigDecimal, String> task) {
            return new BigDecimalSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<BigDecimal, String> task) {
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
package me.tr.jgot.serializer.handlers.impls.number;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.math.BigInteger;

public class BigIntegerSerializerHandler extends SerializerHandler<BigInteger, String> {

    private BigIntegerSerializerHandler(SerializerTask<BigInteger, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        String asString = getObject().toString();
        complete(asString);
    }

    @Override
    public BigIntegerSerializerHandlerFacade getFacade() {
        return BigIntegerSerializerHandlerFacade.getInstance();
    }


    public static class BigIntegerSerializerHandlerFacade implements SerializerHandlerFacade<BigInteger, String> {
        private BigIntegerSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final BigIntegerSerializerHandlerFacade INSTANCE = new BigIntegerSerializerHandlerFacade();
        }

        public static BigIntegerSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<BigInteger, String> newHandler(SerializerTask<BigInteger, String> task) {
            return new BigIntegerSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<BigInteger, String> task) {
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
package me.tr.jgot.serializer.handlers.impls.utils;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.Currency;

public class CurrencySerializerHandler extends SerializerHandler<Currency, String> {

    private CurrencySerializerHandler(SerializerTask<Currency, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        Currency currency = getObject();
        complete(currency.getCurrencyCode());
    }

    @Override
    public CurrencySerializerHandlerFacade getFacade() {
        return CurrencySerializerHandlerFacade.getInstance();
    }


    public static class CurrencySerializerHandlerFacade implements SerializerHandlerFacade<Currency, String> {
        private CurrencySerializerHandlerFacade() {
        }

        private record Holder() {
            private static final CurrencySerializerHandlerFacade INSTANCE = new CurrencySerializerHandlerFacade();
        }

        public static CurrencySerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Currency, String> newHandler(SerializerTask<Currency, String> task) {
            return new CurrencySerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Currency, String> task) {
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
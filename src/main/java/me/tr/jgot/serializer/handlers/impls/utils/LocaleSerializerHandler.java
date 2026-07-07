package me.tr.jgot.serializer.handlers.impls.utils;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.Locale;

public class LocaleSerializerHandler extends SerializerHandler<Locale, String> {

    private LocaleSerializerHandler(SerializerTask<Locale, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        Locale locale = getObject();
        complete(locale.getDisplayName());
    }

    @Override
    public LocaleSerializerHandlerFacade getFacade() {
        return LocaleSerializerHandlerFacade.getInstance();
    }


    public static class LocaleSerializerHandlerFacade implements SerializerHandlerFacade<Locale, String> {
        private LocaleSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final LocaleSerializerHandlerFacade INSTANCE = new LocaleSerializerHandlerFacade();
        }

        public static LocaleSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Locale, String> newHandler(SerializerTask<Locale, String> task) {
            return new LocaleSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Locale, String> task) {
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
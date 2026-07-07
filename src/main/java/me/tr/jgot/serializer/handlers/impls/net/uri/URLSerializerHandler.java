package me.tr.jgot.serializer.handlers.impls.net.uri;

import me.tr.jgot.exceptions.SerializationException;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

public class URLSerializerHandler extends SerializerHandler<URL, String> {

    private URLSerializerHandler(SerializerTask<URL, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        try {
            URI toURI = getObject().toURI();
            URISerializerHandler.URISerializerHandlerFacade.getInstance()
                    .newHandler(getTask().createWithSameResult(toURI));
        } catch (URISyntaxException e) {
            // TODO: Maybe a fallback serialization process?
            throw new SerializationException("Cannot convert " + getObject() + " to an URI.", e);
        }
    }

    @Override
    public URLSerializerHandlerFacade getFacade() {
        return URLSerializerHandlerFacade.getInstance();
    }


    public static class URLSerializerHandlerFacade implements SerializerHandlerFacade<URL, String> {
        private URLSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final URLSerializerHandlerFacade INSTANCE = new URLSerializerHandlerFacade();
        }

        public static URLSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<URL, String> newHandler(SerializerTask<URL, String> task) {
            return new URLSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<URL, String> task) {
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
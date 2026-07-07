package me.tr.jgot.serializer.handlers.impls.utils.string;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.nio.charset.Charset;

public class CharsetSerializerHandler extends SerializerHandler<Charset, String> {

    private CharsetSerializerHandler(SerializerTask<Charset, String> task) {
        super(task);
    }

    @Override
    public void handle() {
        String name = getObject().name();
        complete(name);
    }

    @Override
    public CharsetSerializerHandlerFacade getFacade() {
        return CharsetSerializerHandlerFacade.getInstance();
    }


    public static class CharsetSerializerHandlerFacade implements SerializerHandlerFacade<Charset, String> {
        private CharsetSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final CharsetSerializerHandlerFacade INSTANCE = new CharsetSerializerHandlerFacade();
        }

        public static CharsetSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Charset, String> newHandler(SerializerTask<Charset, String> task) {
            return new CharsetSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Charset, String> task) {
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
package me.tr.jgot.serializer.handlers.impls.utils.string;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.StringJoiner;

public class StringJoinerSerializerHandler extends SerializerHandler<StringJoiner, String> {

    private StringJoinerSerializerHandler(SerializerTask<StringJoiner, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        StringJoiner joiner = getObject();
        complete(joiner.toString());
    }

    @Override
    public StringJoinerSerializerHandlerFacade getFacade() {
        return StringJoinerSerializerHandlerFacade.getInstance();
    }


    public static class StringJoinerSerializerHandlerFacade implements SerializerHandlerFacade<StringJoiner, String> {
        private StringJoinerSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final StringJoinerSerializerHandlerFacade INSTANCE = new StringJoinerSerializerHandlerFacade();
        }

        public static StringJoinerSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<StringJoiner, String> newHandler(SerializerTask<StringJoiner, String> task) {
            return new StringJoinerSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<StringJoiner, String> task) {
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
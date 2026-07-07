package me.tr.jgot.serializer.handlers.impls.utils.string;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

public class StringBufferSerializerHandler extends SerializerHandler<StringBuffer, String> {

    private StringBufferSerializerHandler(SerializerTask<StringBuffer, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        StringBuffer buffer = getObject();
        complete(buffer.toString());
    }

    @Override
    public StringBufferSerializerHandlerFacade getFacade() {
        return StringBufferSerializerHandlerFacade.getInstance();
    }


    public static class StringBufferSerializerHandlerFacade implements SerializerHandlerFacade<StringBuffer, String> {
        private StringBufferSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final StringBufferSerializerHandlerFacade INSTANCE = new StringBufferSerializerHandlerFacade();
        }

        public static StringBufferSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<StringBuffer, String> newHandler(SerializerTask<StringBuffer, String> task) {
            return new StringBufferSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<StringBuffer, String> task) {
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
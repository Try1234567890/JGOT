package me.tr.jgot.serializer.handlers.impls.utils.string;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;


public class StringBuilderSerializerHandler extends SerializerHandler<StringBuilder, String> {

    private StringBuilderSerializerHandler(SerializerTask<StringBuilder, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        StringBuilder builder = getObject();
        complete(builder.toString());
    }

    @Override
    public StringBuilderSerializerHandlerFacade getFacade() {
        return StringBuilderSerializerHandlerFacade.getInstance();
    }


    public static class StringBuilderSerializerHandlerFacade implements SerializerHandlerFacade<StringBuilder, String> {
        private StringBuilderSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final StringBuilderSerializerHandlerFacade INSTANCE = new StringBuilderSerializerHandlerFacade();
        }

        public static StringBuilderSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<StringBuilder, String> newHandler(SerializerTask<StringBuilder, String> task) {
            return new StringBuilderSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<StringBuilder, String> task) {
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
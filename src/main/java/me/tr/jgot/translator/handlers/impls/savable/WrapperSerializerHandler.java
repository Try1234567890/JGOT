package me.tr.jgot.translator.handlers.impls.savable;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

public class WrapperSerializerHandler extends SerializerHandler<Object, Object> {

    private WrapperSerializerHandler(SerializerTask<Object, Object> task) {
        super(task);
    }

    @Override
    public void handle() {
        Object wrapper = getTask().getObject();
        getTask().complete(wrapper);
    }

    @Override
    public TranslatorHandlerFacade<Object, Object> getFacade() {
        return WrapperSerializerHandlerFacade.getInstance();
    }

    public static class WrapperSerializerHandlerFacade implements SerializerHandlerFacade<Object, Object> {
        private WrapperSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final WrapperSerializerHandlerFacade INSTANCE = new WrapperSerializerHandlerFacade();
        }

        public static WrapperSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }


        @Override
        public SerializerHandler<Object, Object> newHandler(SerializerTask<Object, Object> task) {
            return new WrapperSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Object, Object> task) {
            return task.getObjectType().isWrapper();
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }
    }
}

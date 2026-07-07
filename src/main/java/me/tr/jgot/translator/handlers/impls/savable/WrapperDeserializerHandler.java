package me.tr.jgot.translator.handlers.impls.savable;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.deserializer.DeserializerTask;
import me.tr.jgot.deserializer.handlers.DeserializerHandler;
import me.tr.jgot.deserializer.handlers.DeserializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

public class WrapperDeserializerHandler extends DeserializerHandler<Object, Object> {

    private WrapperDeserializerHandler(DeserializerTask<Object, Object> task) {
        super(task);
    }

    @Override
    public void handle() {
        Object wrapper = getTask().getObject();
        getTask().complete(wrapper);
    }

    @Override
    public TranslatorHandlerFacade<Object, Object> getFacade() {
        return WrapperDeserializerHandlerFacade.getInstance();
    }

    public static class WrapperDeserializerHandlerFacade implements DeserializerHandlerFacade<Object, Object> {
        private WrapperDeserializerHandlerFacade() {
        }

        private record Holder() {
            private static final WrapperDeserializerHandlerFacade INSTANCE = new WrapperDeserializerHandlerFacade();
        }

        public static WrapperDeserializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public DeserializerHandler<Object, Object> newHandler(DeserializerTask<Object, Object> task) {
            return new WrapperDeserializerHandler(task);
        }

        @Override
        public boolean canHandle(DeserializerTask<Object, Object> task) {
            GenericType<?> objType = task.getObjectType();
            GenericType<?> outType = task.getOutputType();

            return (objType.isWrapper() && outType.isWrapper())
                    && outType.isAssignableFrom(objType);
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }
    }
}

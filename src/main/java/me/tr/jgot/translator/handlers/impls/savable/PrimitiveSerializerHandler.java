package me.tr.jgot.translator.handlers.impls.savable;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

public class PrimitiveSerializerHandler extends SerializerHandler<Object, Object> {

    protected PrimitiveSerializerHandler(SerializerTask<Object, Object> task) {
        super(task);
    }

    @Override
    public void handle() {
        Object primitive = getTask().getObject();
        getTask().complete(primitive);
    }

    @Override
    public TranslatorHandlerFacade<Object, Object> getFacade() {
        return PrimitiveSerializerHandlerFacade.getInstance();
    }

    public static class PrimitiveSerializerHandlerFacade implements SerializerHandlerFacade<Object, Object> {
        private PrimitiveSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final PrimitiveSerializerHandlerFacade INSTANCE = new PrimitiveSerializerHandlerFacade();
        }

        public static PrimitiveSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Object, Object> newHandler(SerializerTask<Object, Object> task) {
            return new PrimitiveSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Object, Object> task) {
            return task.getObjectType().isPrimitive();
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }
    }
}

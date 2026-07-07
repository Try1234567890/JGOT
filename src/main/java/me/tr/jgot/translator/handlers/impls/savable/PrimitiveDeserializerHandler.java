package me.tr.jgot.translator.handlers.impls.savable;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.deserializer.DeserializerTask;
import me.tr.jgot.deserializer.handlers.DeserializerHandler;
import me.tr.jgot.deserializer.handlers.DeserializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

public class PrimitiveDeserializerHandler extends DeserializerHandler<Object, Object> {

    protected PrimitiveDeserializerHandler(DeserializerTask<Object, Object> task) {
        super(task);
    }

    @Override
    public void handle() {
        Object primitive = getTask().getObject();
        getTask().complete(primitive);
    }

    @Override
    public TranslatorHandlerFacade<Object, Object> getFacade() {
        return PrimitiveDeserializerHandlerFacade.getInstance();
    }

    public static class PrimitiveDeserializerHandlerFacade implements DeserializerHandlerFacade<Object, Object> {
        private PrimitiveDeserializerHandlerFacade() {
        }

        private record Holder() {
            private static final PrimitiveDeserializerHandlerFacade INSTANCE = new PrimitiveDeserializerHandlerFacade();
        }

        public static PrimitiveDeserializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public DeserializerHandler<Object, Object> newHandler(DeserializerTask<Object, Object> task) {
            return new PrimitiveDeserializerHandler(task);
        }

        @Override
        public boolean canHandle(DeserializerTask<Object, Object> task) {
            GenericType<?> objType = task.getObjectType();
            GenericType<?> outType = task.getOutputType();

            return (objType.isPrimitive() && outType.isPrimitive())
                    && outType.isAssignableFrom(objType);
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }
    }
}

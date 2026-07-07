package me.tr.jgot.serializer.handlers.impls.containers;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.lang.ref.Reference;

public class ReferenceSerializerHandler extends ContainerSerializerHandler<Reference<?>, Object> {

    protected ReferenceSerializerHandler(SerializerTask<Reference<?>, Object> task) {
        super(task);
    }

    @Override
    public void handleContainer() {
        Object value = getTask().getObject().get();
        getTask().translateWithSameResult(value);
    }

    @Override
    public int size() {
        Reference<?> object = getTask().getObject();
        return object.get() == null ? 0 : 1;
    }

    @Override
    public boolean isEmpty() {
        Reference<?> object = getTask().getObject();
        return object.get() == null;
    }

    @Override
    public TranslatorHandlerFacade<Reference<?>, Object> getFacade() {
        return ReferenceSerializerHandlerFacade.getInstance();
    }

    public static class ReferenceSerializerHandlerFacade implements SerializerHandlerFacade<Reference<?>, Object> {
        private ReferenceSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final ReferenceSerializerHandlerFacade INSTANCE = new ReferenceSerializerHandlerFacade();
        }

        public static ReferenceSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Reference<?>, Object> newHandler(SerializerTask<Reference<?>, Object> task) {
            return new ReferenceSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Reference<?>, Object> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }
    }
}
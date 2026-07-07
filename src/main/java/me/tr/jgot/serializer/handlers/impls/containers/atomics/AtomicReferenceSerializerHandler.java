package me.tr.jgot.serializer.handlers.impls.containers.atomics;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.serializer.handlers.impls.containers.ContainerSerializerHandler;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.concurrent.atomic.AtomicReference;

public class AtomicReferenceSerializerHandler extends ContainerSerializerHandler<AtomicReference<?>, Object> {


    private AtomicReferenceSerializerHandler(SerializerTask<AtomicReference<?>, Object> task) {
        super(task);
    }

    @Override
    public void handleContainer() {
        Object value = getTask().getObject().get();
        getTask().translateWithSameResult(value);
    }

    @Override
    public int size() {
        AtomicReference<?> object = getTask().getObject();
        return object.get() == null ? 0 : 1;
    }

    @Override
    public boolean isEmpty() {
        AtomicReference<?> object = getTask().getObject();
        return object.get() == null;
    }

    @Override
    public TranslatorHandlerFacade<AtomicReference<?>, Object> getFacade() {
        return AtomicReferenceSerializerHandlerFacade.getInstance();
    }

    public static class AtomicReferenceSerializerHandlerFacade implements SerializerHandlerFacade<AtomicReference<?>, Object> {
        private AtomicReferenceSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final AtomicReferenceSerializerHandlerFacade INSTANCE = new AtomicReferenceSerializerHandlerFacade();
        }

        public static AtomicReferenceSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<AtomicReference<?>, Object> newHandler(SerializerTask<AtomicReference<?>, Object> task) {
            return new AtomicReferenceSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<AtomicReference<?>, Object> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }
    }
}

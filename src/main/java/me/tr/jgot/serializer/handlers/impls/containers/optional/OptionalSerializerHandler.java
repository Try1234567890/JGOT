package me.tr.jgot.serializer.handlers.impls.containers.optional;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.serializer.handlers.impls.containers.ContainerSerializerHandler;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.Optional;

public class OptionalSerializerHandler extends ContainerSerializerHandler<Optional<?>, Object> {

    private OptionalSerializerHandler(SerializerTask<Optional<?>, Object> task) {
        super(task);
    }


    @Override
    public void handleContainer() {
        Object value = getObject().orElse(null);
        getTask().translateWithSameResult(value);
    }

    @Override
    public int size() {
        Optional<?> object = getTask().getObject();
        return object.isEmpty() ? 0 : 1;
    }

    @Override
    public boolean isEmpty() {
        Optional<?> object = getTask().getObject();
        return object.isEmpty();
    }

    @Override
    public TranslatorHandlerFacade<Optional<?>, Object> getFacade() {
        return OptionalSerializerHandlerFacade.getInstance();
    }

    public static class OptionalSerializerHandlerFacade implements SerializerHandlerFacade<Optional<?>, Object> {
        private OptionalSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final OptionalSerializerHandlerFacade INSTANCE = new OptionalSerializerHandlerFacade();
        }

        public static OptionalSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Optional<?>, Object> newHandler(SerializerTask<Optional<?>, Object> task) {
            return new OptionalSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Optional<?>, Object> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }
    }
}

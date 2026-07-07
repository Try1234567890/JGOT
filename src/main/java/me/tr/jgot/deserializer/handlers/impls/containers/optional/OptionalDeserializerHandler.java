package me.tr.jgot.deserializer.handlers.impls.containers.optional;

import me.tr.jgot.deserializer.DeserializerTask;
import me.tr.jgot.deserializer.handlers.DeserializerHandler;
import me.tr.jgot.deserializer.handlers.DeserializerHandlerFacade;
import me.tr.jgot.deserializer.handlers.impls.containers.ContainerDeserializerHandler;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.Optional;

public class OptionalDeserializerHandler extends ContainerDeserializerHandler<Object, Optional<?>> {

    private OptionalDeserializerHandler(DeserializerTask<Object, Optional<?>> task) {
        super(task);
    }


    @Override
    public void handleContainer() {
        Object obj = getObject();
        complete(Optional.ofNullable(obj));
    }

    @Override
    public int size(Optional<?> res) {
        return res.isPresent() ? 1 : 0;
    }

    @Override
    public OptionalDeserializerHandlerFacade getFacade() {
        return OptionalDeserializerHandlerFacade.getInstance();
    }


    public static class OptionalDeserializerHandlerFacade implements DeserializerHandlerFacade<Object, Optional<?>> {
        private OptionalDeserializerHandlerFacade() {
        }

        private record Holder() {
            private static final OptionalDeserializerHandlerFacade INSTANCE = new OptionalDeserializerHandlerFacade();
        }

        public static OptionalDeserializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public DeserializerHandler<Object, Optional<?>> newHandler(DeserializerTask<Object, Optional<?>> task) {
            return new OptionalDeserializerHandler(task);
        }

        @Override
        public boolean canHandle(DeserializerTask<Object, Optional<?>> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

        @Override
        public int priority() {
            return DeserializerHandlerFacade.super.priority();
        }
    }
}
package me.tr.jgot.deserializer.handlers.impls.containers.optional;

import me.tr.jgot.deserializer.DeserializerTask;
import me.tr.jgot.deserializer.handlers.DeserializerHandler;
import me.tr.jgot.deserializer.handlers.DeserializerHandlerFacade;
import me.tr.jgot.deserializer.handlers.impls.containers.ContainerDeserializerHandler;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.OptionalLong;

public class OptionalLongDeserializerHandler extends ContainerDeserializerHandler<Long, OptionalLong> {

    private OptionalLongDeserializerHandler(DeserializerTask<Long, OptionalLong> task) {
        super(task);
    }


    @Override
    public void handleContainer() {
        Long obj = getObject();
        if (obj == null) {
            complete(OptionalLong.empty());
            return;
        }
        complete(OptionalLong.of(obj));
    }

    @Override
    public int size(OptionalLong res) {
        return res.isPresent() ? 1 : 0;
    }

    @Override
    public OptionalLongDeserializerHandlerFacade getFacade() {
        return OptionalLongDeserializerHandlerFacade.getInstance();
    }


    public static class OptionalLongDeserializerHandlerFacade implements DeserializerHandlerFacade<Long, OptionalLong> {
        private OptionalLongDeserializerHandlerFacade() {
        }

        private record Holder() {
            private static final OptionalLongDeserializerHandlerFacade INSTANCE = new OptionalLongDeserializerHandlerFacade();
        }

        public static OptionalLongDeserializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public DeserializerHandler<Long, OptionalLong> newHandler(DeserializerTask<Long, OptionalLong> task) {
            return new OptionalLongDeserializerHandler(task);
        }

        @Override
        public boolean canHandle(DeserializerTask<Long, OptionalLong> task) {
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
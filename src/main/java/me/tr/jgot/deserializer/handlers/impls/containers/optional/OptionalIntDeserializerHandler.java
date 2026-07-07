package me.tr.jgot.deserializer.handlers.impls.containers.optional;

import me.tr.jgot.deserializer.DeserializerTask;
import me.tr.jgot.deserializer.handlers.DeserializerHandler;
import me.tr.jgot.deserializer.handlers.DeserializerHandlerFacade;
import me.tr.jgot.deserializer.handlers.impls.containers.ContainerDeserializerHandler;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.OptionalInt;

public class OptionalIntDeserializerHandler extends ContainerDeserializerHandler<Integer, OptionalInt> {

    private OptionalIntDeserializerHandler(DeserializerTask<Integer, OptionalInt> task) {
        super(task);
    }


    @Override
    public void handleContainer() {
        Integer obj = getObject();
        if (obj == null) {
            complete(OptionalInt.empty());
            return;
        }
        complete(OptionalInt.of(obj));
    }

    @Override
    public int size(OptionalInt res) {
        return res.isPresent() ? 1 : 0;
    }

    @Override
    public OptionalIntDeserializerHandlerFacade getFacade() {
        return OptionalIntDeserializerHandlerFacade.getInstance();
    }


    public static class OptionalIntDeserializerHandlerFacade implements DeserializerHandlerFacade<Integer, OptionalInt> {
        private OptionalIntDeserializerHandlerFacade() {
        }

        private record Holder() {
            private static final OptionalIntDeserializerHandlerFacade INSTANCE = new OptionalIntDeserializerHandlerFacade();
        }

        public static OptionalIntDeserializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public DeserializerHandler<Integer, OptionalInt> newHandler(DeserializerTask<Integer, OptionalInt> task) {
            return new OptionalIntDeserializerHandler(task);
        }

        @Override
        public boolean canHandle(DeserializerTask<Integer, OptionalInt> task) {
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
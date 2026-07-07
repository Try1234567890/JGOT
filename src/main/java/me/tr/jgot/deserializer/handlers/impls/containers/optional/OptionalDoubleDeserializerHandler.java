package me.tr.jgot.deserializer.handlers.impls.containers.optional;

import me.tr.jgot.deserializer.DeserializerTask;
import me.tr.jgot.deserializer.handlers.DeserializerHandler;
import me.tr.jgot.deserializer.handlers.DeserializerHandlerFacade;
import me.tr.jgot.deserializer.handlers.impls.containers.ContainerDeserializerHandler;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.OptionalDouble;

public class OptionalDoubleDeserializerHandler extends ContainerDeserializerHandler<Double, OptionalDouble> {

    private OptionalDoubleDeserializerHandler(DeserializerTask<Double, OptionalDouble> task) {
        super(task);
    }


    @Override
    public void handleContainer() {
        Double obj = getObject();
        if (obj == null) {
            complete(OptionalDouble.empty());
            return;
        }
        complete(OptionalDouble.of(obj));
    }

    @Override
    public int size(OptionalDouble res) {
        return res.isPresent() ? 1 : 0;
    }

    @Override
    public OptionalDoubleDeserializerHandlerFacade getFacade() {
        return OptionalDoubleDeserializerHandlerFacade.getInstance();
    }


    public static class OptionalDoubleDeserializerHandlerFacade implements DeserializerHandlerFacade<Double, OptionalDouble> {
        private OptionalDoubleDeserializerHandlerFacade() {
        }

        private record Holder() {
            private static final OptionalDoubleDeserializerHandlerFacade INSTANCE = new OptionalDoubleDeserializerHandlerFacade();
        }

        public static OptionalDoubleDeserializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public DeserializerHandler<Double, OptionalDouble> newHandler(DeserializerTask<Double, OptionalDouble> task) {
            return new OptionalDoubleDeserializerHandler(task);
        }

        @Override
        public boolean canHandle(DeserializerTask<Double, OptionalDouble> task) {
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
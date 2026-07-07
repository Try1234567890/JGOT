package me.tr.jgot.serializer.handlers.impls.containers.optional;

import me.tr.jgot.annotations.defValues.DefaultValueDouble;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.OptionalDouble;

public class OptionalDoubleSerializerHandler extends SerializerHandler<OptionalDouble, Double> {
    private final DefaultValueDouble defValue;

    private OptionalDoubleSerializerHandler(SerializerTask<OptionalDouble, Double> task) {
        super(task);
        this.defValue = getSource().getAssignableAnnotationOrNull(DefaultValueDouble.class);
    }

    private Double getDefValue() {
        return defValue == null ? null : defValue.value();
    }

    @Override
    public void handle() {
        OptionalDouble value = getObject();

        if (value.isEmpty()) {
            complete(getDefValue());
            return;
        }

        complete(value.getAsDouble());
    }

    @Override
    public OptionalDoubleSerializerHandlerFacade getFacade() {
        return OptionalDoubleSerializerHandlerFacade.getInstance();
    }


    public static class OptionalDoubleSerializerHandlerFacade implements SerializerHandlerFacade<OptionalDouble, Double> {
        private OptionalDoubleSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final OptionalDoubleSerializerHandlerFacade INSTANCE = new OptionalDoubleSerializerHandlerFacade();
        }

        public static OptionalDoubleSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<OptionalDouble, Double> newHandler(SerializerTask<OptionalDouble, Double> task) {
            return new OptionalDoubleSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<OptionalDouble, Double> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

        @Override
        public int priority() {
            return SerializerHandlerFacade.super.priority();
        }
    }
}
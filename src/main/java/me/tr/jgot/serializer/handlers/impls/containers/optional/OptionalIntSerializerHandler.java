package me.tr.jgot.serializer.handlers.impls.containers.optional;

import me.tr.jgot.annotations.defValues.DefaultValueInteger;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.OptionalInt;

public class OptionalIntSerializerHandler extends SerializerHandler<OptionalInt, Integer> {
    private final DefaultValueInteger defValue;

    private OptionalIntSerializerHandler(SerializerTask<OptionalInt, Integer> task) {
        super(task);
        this.defValue = task.getSource().getAnnotationOrNull(DefaultValueInteger.class);
    }

    private Integer getDefValue() {
        return defValue == null ? null : defValue.value();
    }

    @Override
    public void handle() {
        OptionalInt value = getObject();

        if (value.isEmpty()) {
            complete(getDefValue());
            return;
        }

        complete(value.getAsInt());
    }

    @Override
    public OptionalIntSerializerHandlerFacade getFacade() {
        return OptionalIntSerializerHandlerFacade.getInstance();
    }


    public static class OptionalIntSerializerHandlerFacade implements SerializerHandlerFacade<OptionalInt, Integer> {
        private OptionalIntSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final OptionalIntSerializerHandlerFacade INSTANCE = new OptionalIntSerializerHandlerFacade();
        }

        public static OptionalIntSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<OptionalInt, Integer> newHandler(SerializerTask<OptionalInt, Integer> task) {
            return new OptionalIntSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<OptionalInt, Integer> task) {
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
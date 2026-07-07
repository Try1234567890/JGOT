package me.tr.jgot.serializer.handlers.impls.containers.optional;

import me.tr.jgot.annotations.defValues.DefaultValueLong;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.OptionalLong;

public class OptionalLongSerializerHandler extends SerializerHandler<OptionalLong, Long> {
    private final DefaultValueLong defValue;

    private OptionalLongSerializerHandler(SerializerTask<OptionalLong, Long> task) {
        super(task);
        this.defValue = getSource().getAssignableAnnotationOrNull(DefaultValueLong.class);
    }


    private Long getDefValue() {
        return defValue == null ? null : defValue.value();
    }

    @Override
    public void handle() {
        OptionalLong value = getObject();

        if (value.isEmpty()) {
            complete(getDefValue());
            return;
        }

        complete(value.getAsLong());
    }

    @Override
    public OptionalLongSerializerHandlerFacade getFacade() {
        return OptionalLongSerializerHandlerFacade.getInstance();
    }


    public static class OptionalLongSerializerHandlerFacade implements SerializerHandlerFacade<OptionalLong, Long> {
        private OptionalLongSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final OptionalLongSerializerHandlerFacade INSTANCE = new OptionalLongSerializerHandlerFacade();
        }

        public static OptionalLongSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<OptionalLong, Long> newHandler(SerializerTask<OptionalLong, Long> task) {
            return new OptionalLongSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<OptionalLong, Long> task) {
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
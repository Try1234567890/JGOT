package me.tr.jgot.serializer.handlers.impls.java;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

public class EnumSerializerHandler extends SerializerHandler<Enum<?>, String> {

    private EnumSerializerHandler(SerializerTask<Enum<?>, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        String name = getObject().name();
        complete(name);
    }

    @Override
    public EnumSerializerHandlerFacade getFacade() {
        return EnumSerializerHandlerFacade.getInstance();
    }


    public static class EnumSerializerHandlerFacade implements SerializerHandlerFacade<Enum<?>, String> {
        private EnumSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final EnumSerializerHandlerFacade INSTANCE = new EnumSerializerHandlerFacade();
        }

        public static EnumSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Enum<?>, String> newHandler(SerializerTask<Enum<?>, String> task) {
            return new EnumSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Enum<?>, String> task) {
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
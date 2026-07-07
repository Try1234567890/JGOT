package me.tr.jgot.serializer.handlers.impls.java;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.lang.reflect.Type;

public class TypeSerializerHandler extends SerializerHandler<Type, String> {

    private TypeSerializerHandler(SerializerTask<Type, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        String typeName = getObject().getTypeName();
        complete(typeName);
    }

    @Override
    public TypeSerializerHandlerFacade getFacade() {
        return TypeSerializerHandlerFacade.getInstance();
    }


    public static class TypeSerializerHandlerFacade implements SerializerHandlerFacade<Type, String> {
        private TypeSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final TypeSerializerHandlerFacade INSTANCE = new TypeSerializerHandlerFacade();
        }

        public static TypeSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Type, String> newHandler(SerializerTask<Type, String> task) {
            return new TypeSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Type, String> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

        @Override
        public int priority() {
            // Decrease the priority to allow the
            // evaluation of specialized handlers
            // over this one. E.g. ClassSerializerHandler.
            return -1;
        }
    }
}
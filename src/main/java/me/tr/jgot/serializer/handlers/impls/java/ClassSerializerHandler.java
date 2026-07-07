package me.tr.jgot.serializer.handlers.impls.java;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

public class ClassSerializerHandler extends SerializerHandler<Class<?>, String> {

    private ClassSerializerHandler(SerializerTask<Class<?>, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        String className = getObject().getName();
        complete(className);
    }

    @Override
    public ClassSerializerHandlerFacade getFacade() {
        return ClassSerializerHandlerFacade.getInstance();
    }


    public static class ClassSerializerHandlerFacade implements SerializerHandlerFacade<Class<?>, String> {
        private ClassSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final ClassSerializerHandlerFacade INSTANCE = new ClassSerializerHandlerFacade();
        }

        public static ClassSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Class<?>, String> newHandler(SerializerTask<Class<?>, String> task) {
            return new ClassSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Class<?>, String> task) {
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
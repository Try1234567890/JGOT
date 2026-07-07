package me.tr.jgot.serializer.handlers.impls.containers.atomics;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicIntegerSerializerHandler extends SerializerHandler<AtomicInteger, Integer> {


    private AtomicIntegerSerializerHandler(SerializerTask<AtomicInteger, Integer> task) {
        super(task);
    }

    @Override
    public void handle() {
        Integer value = getTask().getObject().get();
        getTask().translateWithSameResult(value);
    }

    @Override
    public TranslatorHandlerFacade<AtomicInteger, Integer> getFacade() {
        return AtomicIntegerSerializerHandlerFacade.getInstance();
    }

    public static class AtomicIntegerSerializerHandlerFacade implements SerializerHandlerFacade<AtomicInteger, Integer> {
        private AtomicIntegerSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final AtomicIntegerSerializerHandlerFacade INSTANCE = new AtomicIntegerSerializerHandlerFacade();
        }

        public static AtomicIntegerSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<AtomicInteger, Integer> newHandler(SerializerTask<AtomicInteger, Integer> task) {
            return new AtomicIntegerSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<AtomicInteger, Integer> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }
    }
}

package me.tr.jgot.serializer.handlers.impls.containers.atomics;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.concurrent.atomic.AtomicLong;

public class AtomicLongSerializerHandler extends SerializerHandler<AtomicLong, Long> {


    private AtomicLongSerializerHandler(SerializerTask<AtomicLong, Long> task) {
        super(task);
    }

    @Override
    public void handle() {
        Long value = getTask().getObject().get();
        getTask().translateWithSameResult(value);
    }


    @Override
    public TranslatorHandlerFacade<AtomicLong, Long> getFacade() {
        return AtomicLongSerializerHandlerFacade.getInstance();
    }

    public static class AtomicLongSerializerHandlerFacade implements SerializerHandlerFacade<AtomicLong, Long> {
        private AtomicLongSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final AtomicLongSerializerHandlerFacade INSTANCE = new AtomicLongSerializerHandlerFacade();
        }

        public static AtomicLongSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<AtomicLong, Long> newHandler(SerializerTask<AtomicLong, Long> task) {
            return new AtomicLongSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<AtomicLong, Long> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }
    }
}

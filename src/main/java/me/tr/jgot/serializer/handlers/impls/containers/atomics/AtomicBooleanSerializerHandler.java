package me.tr.jgot.serializer.handlers.impls.containers.atomics;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.concurrent.atomic.AtomicBoolean;

public class AtomicBooleanSerializerHandler extends SerializerHandler<AtomicBoolean, Boolean> {


    private AtomicBooleanSerializerHandler(SerializerTask<AtomicBoolean, Boolean> task) {
        super(task);
    }

    @Override
    public void handle() {
        boolean value = getTask().getObject().get();
        getTask().translateWithSameResult(value);
    }

    @Override
    public TranslatorHandlerFacade<AtomicBoolean, Boolean> getFacade() {
        return AtomicBooleanSerializerHandlerFacade.getInstance();
    }

    public static class AtomicBooleanSerializerHandlerFacade implements SerializerHandlerFacade<AtomicBoolean, Boolean> {
        private AtomicBooleanSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final AtomicBooleanSerializerHandlerFacade INSTANCE = new AtomicBooleanSerializerHandlerFacade();
        }

        public static AtomicBooleanSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<AtomicBoolean, Boolean> newHandler(SerializerTask<AtomicBoolean, Boolean> task) {
            return new AtomicBooleanSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<AtomicBoolean, Boolean> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }
    }
}

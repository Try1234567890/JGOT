package me.tr.jgot.serializer.handlers.impls.io;

import me.tr.jgot.annotations.translators.handlers.file.Canonical;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.nio.file.Path;

public class CanonicalPathSerializerHandler extends SerializerHandler<Path, String> {

    private CanonicalPathSerializerHandler(SerializerTask<Path, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        String canonical = getObject().normalize().toString();
        complete(canonical);
    }

    @Override
    public CanonicalPathSerializerHandlerFacade getFacade() {
        return CanonicalPathSerializerHandlerFacade.getInstance();
    }


    public static class CanonicalPathSerializerHandlerFacade implements SerializerHandlerFacade<Path, String> {
        private CanonicalPathSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final CanonicalPathSerializerHandlerFacade INSTANCE = new CanonicalPathSerializerHandlerFacade();
        }

        public static CanonicalPathSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Path, String> newHandler(SerializerTask<Path, String> task) {
            return new CanonicalPathSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Path, String> task) {
            return task.getSource().isAnnotationAssignable(Canonical.class) != null;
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
package me.tr.jgot.serializer.handlers.impls.io;

import me.tr.jgot.annotations.translators.handlers.file.Canonical;
import me.tr.jgot.exceptions.SerializationException;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.io.File;
import java.io.IOException;

public class CanonicalFileSerializerHandler extends SerializerHandler<File, String> {

    private CanonicalFileSerializerHandler(SerializerTask<File, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        try {
            String canonical = getObject().getCanonicalPath();
            complete(canonical);
        } catch (IOException e) {
            throw new SerializationException("An error occurs while resolving canonical path of " + getObject(), e);
        }
    }

    @Override
    public CanonicalFileSerializerHandlerFacade getFacade() {
        return CanonicalFileSerializerHandlerFacade.getInstance();
    }


    public static class CanonicalFileSerializerHandlerFacade implements SerializerHandlerFacade<File, String> {
        private CanonicalFileSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final CanonicalFileSerializerHandlerFacade INSTANCE = new CanonicalFileSerializerHandlerFacade();
        }

        public static CanonicalFileSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<File, String> newHandler(SerializerTask<File, String> task) {
            return new CanonicalFileSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<File, String> task) {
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
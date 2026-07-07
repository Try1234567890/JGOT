package me.tr.jgot.serializer.handlers.impls.io;

import me.tr.jgot.annotations.translators.handlers.file.Absolute;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.nio.file.Path;


public class AbsolutePathSerializerHandler extends SerializerHandler<Path, String> {

    private AbsolutePathSerializerHandler(SerializerTask<Path, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        String absolute = getObject().toAbsolutePath().toString();
        complete(absolute);
    }

    @Override
    public AbsolutePathSerializerHandlerFacade getFacade() {
        return AbsolutePathSerializerHandlerFacade.getInstance();
    }


    public static class AbsolutePathSerializerHandlerFacade implements SerializerHandlerFacade<Path, String> {
        private AbsolutePathSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final AbsolutePathSerializerHandlerFacade INSTANCE = new AbsolutePathSerializerHandlerFacade();
        }

        public static AbsolutePathSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Path, String> newHandler(SerializerTask<Path, String> task) {
            return new AbsolutePathSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Path, String> task) {
            return task.getSource().isAnnotationAssignable(Absolute.class) != null;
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
package me.tr.jgot.serializer.handlers.impls.io;

import me.tr.jgot.annotations.translators.handlers.file.FileName;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.nio.file.Path;


public class PathNameSerializerHandler extends SerializerHandler<Path, String> {

    private PathNameSerializerHandler(SerializerTask<Path, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        String name = getObject().getFileName().toString();
        complete(name);
    }

    @Override
    public PathNameSerializerHandlerFacade getFacade() {
        return PathNameSerializerHandlerFacade.getInstance();
    }


    public static class PathNameSerializerHandlerFacade implements SerializerHandlerFacade<Path, String> {
        private PathNameSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final PathNameSerializerHandlerFacade INSTANCE = new PathNameSerializerHandlerFacade();
        }

        public static PathNameSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Path, String> newHandler(SerializerTask<Path, String> task) {
            return new PathNameSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Path, String> task) {
            return task.getSource().isAnnotationAssignable(FileName.class) != null;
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
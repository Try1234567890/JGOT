package me.tr.jgot.serializer.handlers.impls.io;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.nio.file.Path;


public class PathSerializerHandler extends SerializerHandler<Path, String> {

    private PathSerializerHandler(SerializerTask<Path, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        String relative = getObject().toString();
        complete(relative);
    }

    @Override
    public PathSerializerHandlerFacade getFacade() {
        return PathSerializerHandlerFacade.getInstance();
    }


    public static class PathSerializerHandlerFacade implements SerializerHandlerFacade<Path, String> {
        private PathSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final PathSerializerHandlerFacade INSTANCE = new PathSerializerHandlerFacade();
        }

        public static PathSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Path, String> newHandler(SerializerTask<Path, String> task) {
            return new PathSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Path, String> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

        @Override
        public int priority() {
            return -1;
        }
    }
}
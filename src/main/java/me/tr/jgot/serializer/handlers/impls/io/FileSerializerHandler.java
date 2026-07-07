package me.tr.jgot.serializer.handlers.impls.io;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.io.File;

public class FileSerializerHandler extends SerializerHandler<File, String> {

    private FileSerializerHandler(SerializerTask<File, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        String relative = getObject().getPath();
        complete(relative);
    }

    @Override
    public FileSerializerHandlerFacade getFacade() {
        return FileSerializerHandlerFacade.getInstance();
    }


    public static class FileSerializerHandlerFacade implements SerializerHandlerFacade<File, String> {
        private FileSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final FileSerializerHandlerFacade INSTANCE = new FileSerializerHandlerFacade();
        }

        public static FileSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<File, String> newHandler(SerializerTask<File, String> task) {
            return new FileSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<File, String> task) {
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
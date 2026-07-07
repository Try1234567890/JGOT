package me.tr.jgot.serializer.handlers.impls.io;

import me.tr.jgot.annotations.translators.handlers.file.FileName;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.io.File;

public class FileNameSerializerHandler extends SerializerHandler<File, String> {

    private FileNameSerializerHandler(SerializerTask<File, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        String name = getObject().getName();
        complete(name);
    }

    @Override
    public FileNameSerializerHandlerFacade getFacade() {
        return FileNameSerializerHandlerFacade.getInstance();
    }


    public static class FileNameSerializerHandlerFacade implements SerializerHandlerFacade<File, String> {
        private FileNameSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final FileNameSerializerHandlerFacade INSTANCE = new FileNameSerializerHandlerFacade();
        }

        public static FileNameSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<File, String> newHandler(SerializerTask<File, String> task) {
            return new FileNameSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<File, String> task) {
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
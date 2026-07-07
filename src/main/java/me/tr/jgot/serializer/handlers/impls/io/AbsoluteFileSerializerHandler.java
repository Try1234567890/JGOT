package me.tr.jgot.serializer.handlers.impls.io;

import me.tr.jgot.annotations.translators.handlers.file.Absolute;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.io.File;

public class AbsoluteFileSerializerHandler extends SerializerHandler<File, String> {

    private AbsoluteFileSerializerHandler(SerializerTask<File, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        String absolute = getObject().getAbsolutePath();
        complete(absolute);
    }

    @Override
    public AbsoluteFileSerializerHandlerFacade getFacade() {
        return AbsoluteFileSerializerHandlerFacade.getInstance();
    }


    public static class AbsoluteFileSerializerHandlerFacade implements SerializerHandlerFacade<File, String> {
        private AbsoluteFileSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final AbsoluteFileSerializerHandlerFacade INSTANCE = new AbsoluteFileSerializerHandlerFacade();
        }

        public static AbsoluteFileSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<File, String> newHandler(SerializerTask<File, String> task) {
            return new AbsoluteFileSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<File, String> task) {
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
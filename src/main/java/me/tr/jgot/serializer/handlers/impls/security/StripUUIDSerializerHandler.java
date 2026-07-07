package me.tr.jgot.serializer.handlers.impls.security;

import me.tr.jgot.annotations.translators.handlers.Strip;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.UUID;

public class StripUUIDSerializerHandler extends SerializerHandler<UUID, String> {

    private StripUUIDSerializerHandler(SerializerTask<UUID, String> task) {
        super(task);
    }

    @Override
    public void handle() {
        String asString = getObject()
                .toString()
                .replace("-", "");
        complete(asString);
    }

    @Override
    public StripUUIDSerializerHandlerFacade getFacade() {
        return StripUUIDSerializerHandlerFacade.getInstance();
    }


    public static class StripUUIDSerializerHandlerFacade implements SerializerHandlerFacade<UUID, String> {
        private StripUUIDSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final StripUUIDSerializerHandlerFacade INSTANCE = new StripUUIDSerializerHandlerFacade();
        }

        public static StripUUIDSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<UUID, String> newHandler(SerializerTask<UUID, String> task) {
            return new StripUUIDSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<UUID, String> task) {
            return task.getSource().isAnnotationAssignable(Strip.class) != null;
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
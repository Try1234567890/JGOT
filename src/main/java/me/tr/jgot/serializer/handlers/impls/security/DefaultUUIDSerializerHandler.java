package me.tr.jgot.serializer.handlers.impls.security;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.UUID;

public class DefaultUUIDSerializerHandler extends SerializerHandler<UUID, String> {

    private DefaultUUIDSerializerHandler(SerializerTask<UUID, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        UUID uuid = getTask().getObject();
        complete(uuid.toString());
    }

    @Override
    public DefaultUUIDSerializerHandlerFacade getFacade() {
        return DefaultUUIDSerializerHandlerFacade.getInstance();
    }


    public static class DefaultUUIDSerializerHandlerFacade implements SerializerHandlerFacade<UUID, String> {
        private DefaultUUIDSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final DefaultUUIDSerializerHandlerFacade INSTANCE = new DefaultUUIDSerializerHandlerFacade();
        }

        public static DefaultUUIDSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<UUID, String> newHandler(SerializerTask<UUID, String> task) {
            return new DefaultUUIDSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<UUID, String> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

        @Override
        public int priority() {
            // Decrease the priority by 1 to prioritize
            // the UUID-annotation-handlers over this one.
            return -1;
        }
    }
}
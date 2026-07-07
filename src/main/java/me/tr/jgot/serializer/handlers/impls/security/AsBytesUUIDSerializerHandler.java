package me.tr.jgot.serializer.handlers.impls.security;

import me.tr.jgot.annotations.translators.handlers.AsBytes;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.nio.ByteBuffer;
import java.util.UUID;

public class AsBytesUUIDSerializerHandler extends SerializerHandler<UUID, byte[]> {
    private final AsBytes ann;

    private AsBytesUUIDSerializerHandler(SerializerTask<UUID, byte[]> task) {
        super(task);
        this.ann = task.getSource().getAssignableAnnotationOrThrown(AsBytes.class);
    }


    @Override
    public void handle() {
        UUID uuid = getTask().getObject();
        ByteBuffer buffer = ByteBuffer.wrap(new byte[16]);
        buffer.order(ann.order().asByteOrder());

        buffer.putLong(uuid.getMostSignificantBits());
        buffer.putLong(uuid.getLeastSignificantBits());

        complete(buffer.array());
    }

    @Override
    public AsBytesUUIDSerializerHandlerFacade getFacade() {
        return AsBytesUUIDSerializerHandlerFacade.getInstance();
    }


    public static class AsBytesUUIDSerializerHandlerFacade implements SerializerHandlerFacade<UUID, byte[]> {
        private AsBytesUUIDSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final AsBytesUUIDSerializerHandlerFacade INSTANCE = new AsBytesUUIDSerializerHandlerFacade();
        }

        public static AsBytesUUIDSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<UUID, byte[]> newHandler(SerializerTask<UUID, byte[]> task) {
            return new AsBytesUUIDSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<UUID, byte[]> task) {
            return task.getSource().isAnnotationAssignable(AsBytes.class) != null;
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
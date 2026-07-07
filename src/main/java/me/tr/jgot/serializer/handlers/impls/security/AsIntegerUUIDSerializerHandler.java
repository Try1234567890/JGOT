package me.tr.jgot.serializer.handlers.impls.security;

import me.tr.jgot.annotations.translators.handlers.AsInteger;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.UUID;

public class AsIntegerUUIDSerializerHandler extends SerializerHandler<UUID, BigInteger> {
    private final AsInteger ann;

    private AsIntegerUUIDSerializerHandler(SerializerTask<UUID, BigInteger> task) {
        super(task);
        this.ann = task.getSource().getAssignableAnnotationOrThrown(AsInteger.class);
    }

    @Override
    public void handle() {
        UUID uuid = getTask().getObject();
        ByteBuffer buffer = ByteBuffer.wrap(new byte[16]);
        buffer.order(ann.order().asByteOrder());

        // Write the 128 bits of the UUID
        buffer.putLong(uuid.getMostSignificantBits());
        buffer.putLong(uuid.getLeastSignificantBits());

        // Convert bytes to a positive BigInteger (signum = 1 ensures it's unsigned)
        BigInteger asInt = new BigInteger(1, buffer.array());
        complete(asInt);
    }

    @Override
    public AsIntegerUUIDSerializerHandlerFacade getFacade() {
        return AsIntegerUUIDSerializerHandlerFacade.getInstance();
    }


    public static class AsIntegerUUIDSerializerHandlerFacade implements SerializerHandlerFacade<UUID, BigInteger> {
        private AsIntegerUUIDSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final AsIntegerUUIDSerializerHandlerFacade INSTANCE = new AsIntegerUUIDSerializerHandlerFacade();
        }

        public static AsIntegerUUIDSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<UUID, BigInteger> newHandler(SerializerTask<UUID, BigInteger> task) {
            return new AsIntegerUUIDSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<UUID, BigInteger> task) {
            return task.getSource().isAnnotationAssignable(AsInteger.class) != null;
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
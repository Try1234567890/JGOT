package me.tr.jgot.serializer.handlers.impls.containers.arrays;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.results.ImmutableTypedResult;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.serializer.handlers.impls.containers.ContainerSerializerHandler;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

public class ByteArraysSerializerHandler extends ContainerSerializerHandler<byte[], byte[]> {

    private ByteArraysSerializerHandler(SerializerTask<byte[], byte[]> task) {
        super(task);
    }

    @Override
    public void handleContainer() {
        byte[] rawArray = getTask().getObject();
        byte[] newArray = new byte[rawArray.length];

        for (int i = 0; i < rawArray.length; i++) {
            int finalI = i;
            byte rawValue = rawArray[finalI];

            getTask().translateWithOutput(
                    rawValue, GenericType.of(byte.class),
                    new ImmutableTypedResult<>((newValue) -> newArray[finalI] = newValue));

        }

        complete(newArray);
    }


    @Override
    public int size() {
        return getTask().getObject().length;
    }

    @Override
    public TranslatorHandlerFacade<byte[], byte[]> getFacade() {
        return ByteArraysSerializerHandlerFacade.getInstance();
    }

    public static class ByteArraysSerializerHandlerFacade implements SerializerHandlerFacade<byte[], byte[]> {
        private ByteArraysSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final ByteArraysSerializerHandlerFacade INSTANCE = new ByteArraysSerializerHandlerFacade();
        }

        public static ByteArraysSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<byte[], byte[]> newHandler(SerializerTask<byte[], byte[]> task) {
            return new ByteArraysSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<byte[], byte[]> task) {
            return true;
        }

        @Override
        public GenericType<?> getInputType() {
            return GenericType.of(byte[].class, byte.class);
        }

        @Override
        public GenericType<?> getOutputType() {
            return GenericType.of(byte[].class, byte.class);
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

    }
}

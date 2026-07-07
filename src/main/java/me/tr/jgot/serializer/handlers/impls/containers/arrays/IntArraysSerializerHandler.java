package me.tr.jgot.serializer.handlers.impls.containers.arrays;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.results.ImmutableTypedResult;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.serializer.handlers.impls.containers.ContainerSerializerHandler;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

public class IntArraysSerializerHandler extends ContainerSerializerHandler<int[], int[]> {
    private IntArraysSerializerHandler(SerializerTask<int[], int[]> task) {
        super(task);
    }

    @Override
    public void handleContainer() {
        int[] rawArray = getTask().getObject();
        int[] newArray = new int[rawArray.length];

        for (int i = 0; i < rawArray.length; i++) {
            int finalI = i;
            int rawValue = rawArray[finalI];

            getTask().translateWithOutput(
                    rawValue, GenericType.of(int.class),
                    new ImmutableTypedResult<>((newValue) -> newArray[finalI] = newValue));

        }

        complete(newArray);
    }

    @Override
    public int size() {
        return getTask().getObject().length;
    }

    @Override
    public TranslatorHandlerFacade<int[], int[]> getFacade() {
        return IntArraysSerializerHandlerFacade.getInstance();
    }

    public static class IntArraysSerializerHandlerFacade implements SerializerHandlerFacade<int[], int[]> {
        private IntArraysSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final IntArraysSerializerHandlerFacade INSTANCE = new IntArraysSerializerHandlerFacade();
        }

        public static IntArraysSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<int[], int[]> newHandler(SerializerTask<int[], int[]> task) {
            return new IntArraysSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<int[], int[]> task) {
            return true;
        }

        @Override
        public GenericType<?> getInputType() {
            return GenericType.of(int[].class, int.class);
        }

        @Override
        public GenericType<?> getOutputType() {
            return GenericType.of(int[].class, int.class);
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

    }
}

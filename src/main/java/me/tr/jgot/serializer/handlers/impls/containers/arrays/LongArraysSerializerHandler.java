package me.tr.jgot.serializer.handlers.impls.containers.arrays;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.results.ImmutableTypedResult;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.serializer.handlers.impls.containers.ContainerSerializerHandler;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

public class LongArraysSerializerHandler extends ContainerSerializerHandler<long[], long[]> {

    private LongArraysSerializerHandler(SerializerTask<long[], long[]> task) {
        super(task);
    }

    @Override
    public void handleContainer() {
        long[] rawArray = getTask().getObject();
        long[] newArray = new long[rawArray.length];

        for (int i = 0; i < rawArray.length; i++) {
            int finalI = i;
            long rawValue = rawArray[finalI];

            getTask().translateWithOutput(
                    rawValue, GenericType.of(long.class),
                    new ImmutableTypedResult<>((newValue) -> newArray[finalI] = newValue));
        }

        complete(newArray);
    }


    @Override
    public int size() {
        return getTask().getObject().length;
    }

    @Override
    public TranslatorHandlerFacade<long[], long[]> getFacade() {
        return LongArraysSerializerHandlerFacade.getInstance();
    }

    public static class LongArraysSerializerHandlerFacade implements SerializerHandlerFacade<long[], long[]> {
        private LongArraysSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final LongArraysSerializerHandlerFacade INSTANCE = new LongArraysSerializerHandlerFacade();
        }

        public static LongArraysSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<long[], long[]> newHandler(SerializerTask<long[], long[]> task) {
            return new LongArraysSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<long[], long[]> task) {
            return true;
        }

        @Override
        public GenericType<?> getInputType() {
            return GenericType.of(long[].class, long.class);
        }

        @Override
        public GenericType<?> getOutputType() {
            return GenericType.of(long[].class, long.class);
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

    }
}

package me.tr.jgot.serializer.handlers.impls.containers.atomics;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.results.ImmutableTypedResult;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.serializer.handlers.impls.containers.ContainerSerializerHandler;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.concurrent.atomic.AtomicIntegerArray;

public class AtomicLongArraySerializerHandler extends ContainerSerializerHandler<AtomicIntegerArray, long[]> {


    private AtomicLongArraySerializerHandler(SerializerTask<AtomicIntegerArray, long[]> task) {
        super(task);
    }

    @Override
    public void handleContainer() {
        AtomicIntegerArray rawArray = getTask().getObject();
        int len = rawArray.length();
        long[] newArray = new long[len];

        for (int i = 0; i < len; i++) {
            final int finalI = i;
            long rawValue = rawArray.get(i);

            getTask().translateWithOutput(
                    rawValue, GenericType.of(long.class),
                    new ImmutableTypedResult<>((newValue) -> newArray[finalI] = newValue)
            );
        }

        complete(newArray);
    }

    @Override
    public int size() {
        return getTask().getObject().length();
    }

    @Override
    public TranslatorHandlerFacade<AtomicIntegerArray, long[]> getFacade() {
        return AtomicLongArraySerializerHandlerFacade.getInstance();
    }

    public static class AtomicLongArraySerializerHandlerFacade implements SerializerHandlerFacade<AtomicIntegerArray, long[]> {
        private AtomicLongArraySerializerHandlerFacade() {
        }

        private record Holder() {
            private static final AtomicLongArraySerializerHandlerFacade INSTANCE = new AtomicLongArraySerializerHandlerFacade();
        }

        public static AtomicLongArraySerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<AtomicIntegerArray, long[]> newHandler(SerializerTask<AtomicIntegerArray, long[]> task) {
            return new AtomicLongArraySerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<AtomicIntegerArray, long[]> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }
    }
}

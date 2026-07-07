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

public class AtomicIntegerArraySerializerHandler extends ContainerSerializerHandler<AtomicIntegerArray, int[]> {


    private AtomicIntegerArraySerializerHandler(SerializerTask<AtomicIntegerArray, int[]> task) {
        super(task);
    }

    @Override
    public void handleContainer() {
        AtomicIntegerArray rawArray = getTask().getObject();
        int len = rawArray.length();
        int[] newArray = new int[len];

        for (int i = 0; i < len; i++) {
            final int finalI = i;
            int rawValue = rawArray.get(i);

            getTask().translateWithOutput(
                    rawValue, GenericType.of(int.class),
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
    public TranslatorHandlerFacade<AtomicIntegerArray, int[]> getFacade() {
        return AtomicIntegerArraySerializerHandlerFacade.getInstance();
    }

    public static class AtomicIntegerArraySerializerHandlerFacade implements SerializerHandlerFacade<AtomicIntegerArray, int[]> {
        private AtomicIntegerArraySerializerHandlerFacade() {
        }

        private record Holder() {
            private static final AtomicIntegerArraySerializerHandlerFacade INSTANCE = new AtomicIntegerArraySerializerHandlerFacade();
        }

        public static AtomicIntegerArraySerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<AtomicIntegerArray, int[]> newHandler(SerializerTask<AtomicIntegerArray, int[]> task) {
            return new AtomicIntegerArraySerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<AtomicIntegerArray, int[]> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }
    }
}

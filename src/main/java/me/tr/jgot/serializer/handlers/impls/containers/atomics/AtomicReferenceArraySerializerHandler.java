package me.tr.jgot.serializer.handlers.impls.containers.atomics;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.results.ImmutableTypedResult;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.serializer.handlers.impls.containers.ContainerSerializerHandler;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.lang.reflect.Array;
import java.util.concurrent.atomic.AtomicReferenceArray;

public class AtomicReferenceArraySerializerHandler extends ContainerSerializerHandler<AtomicReferenceArray<?>, Object[]> {


    private AtomicReferenceArraySerializerHandler(SerializerTask<AtomicReferenceArray<?>, Object[]> task) {
        super(task);
    }

    @Override
    public void handleContainer() {
        GenericType<?> type = getTask().getOutputArgumentAtOrDefault(0, Object.class);
        AtomicReferenceArray<?> rawArray = getTask().getObject();
        int len = rawArray.length();
        Object newArray = Array.newInstance(type.getTypeClass(), len);

        for (int i = 0; i < len; i++) {
            final int finalI = i;
            Object rawValue = rawArray.get(i);

            getTask().translateWithOutput(
                    rawValue, type,
                    new ImmutableTypedResult<>((newValue) -> Array.set(newArray, finalI, newValue))
            );
        }

        complete((Object[]) newArray);
    }

    @Override
    public int size() {
        return getTask().getObject().length();
    }

    @Override
    public TranslatorHandlerFacade<AtomicReferenceArray<?>, Object[]> getFacade() {
        return AtomicReferenceArraySerializerHandlerFacade.getInstance();
    }

    public static class AtomicReferenceArraySerializerHandlerFacade implements SerializerHandlerFacade<AtomicReferenceArray<?>, Object[]> {
        private AtomicReferenceArraySerializerHandlerFacade() {
        }

        private record Holder() {
            private static final AtomicReferenceArraySerializerHandlerFacade INSTANCE = new AtomicReferenceArraySerializerHandlerFacade();
        }

        public static AtomicReferenceArraySerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<AtomicReferenceArray<?>, Object[]> newHandler(SerializerTask<AtomicReferenceArray<?>, Object[]> task) {
            return new AtomicReferenceArraySerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<AtomicReferenceArray<?>, Object[]> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }
    }
}

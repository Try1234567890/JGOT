package me.tr.jgot.serializer.handlers.impls.containers.arrays;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.results.ImmutableTypedResult;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.serializer.handlers.impls.containers.ContainerSerializerHandler;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

public class BooleanArraysSerializerHandler extends ContainerSerializerHandler<boolean[], boolean[]> {

    private BooleanArraysSerializerHandler(SerializerTask<boolean[], boolean[]> task) {
        super(task);
    }

    @Override
    public void handleContainer() {
        boolean[] rawArray = getTask().getObject();
        boolean[] newArray = new boolean[rawArray.length];

        for (int i = 0; i < rawArray.length; i++) {
            int finalI = i;
            boolean rawValue = rawArray[finalI];

            getTask().translateWithOutput(
                    rawValue, GenericType.of(boolean.class),
                    new ImmutableTypedResult<>((newValue) -> newArray[finalI] = newValue));

        }

        complete(newArray);
    }


    @Override
    public int size() {
        return getTask().getObject().length;
    }

    @Override
    public TranslatorHandlerFacade<boolean[], boolean[]> getFacade() {
        return BooleanArraysSerializerHandlerFacade.getInstance();
    }

    public static class BooleanArraysSerializerHandlerFacade implements SerializerHandlerFacade<boolean[], boolean[]> {
        private BooleanArraysSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final BooleanArraysSerializerHandlerFacade INSTANCE = new BooleanArraysSerializerHandlerFacade();
        }

        public static BooleanArraysSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<boolean[], boolean[]> newHandler(SerializerTask<boolean[], boolean[]> task) {
            return new BooleanArraysSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<boolean[], boolean[]> task) {
            return true;
        }

        @Override
        public GenericType<?> getInputType() {
            return GenericType.of(boolean[].class, boolean.class);
        }

        @Override
        public GenericType<?> getOutputType() {
            return GenericType.of(boolean[].class, boolean.class);
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }
    }
}

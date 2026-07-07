package me.tr.jgot.serializer.handlers.impls.containers.arrays;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.results.ImmutableTypedResult;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.serializer.handlers.impls.containers.ContainerSerializerHandler;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

public class StringArraysSerializerHandler extends ContainerSerializerHandler<String[], String[]> {

    private StringArraysSerializerHandler(SerializerTask<String[], String[]> task) {
        super(task);
    }

    @Override
    public void handleContainer() {
        String[] rawArray = getTask().getObject();
        String[] newArray = new String[rawArray.length];

        for (int i = 0; i < rawArray.length; i++) {
            int finalI = i;
            String rawValue = rawArray[finalI];

            getTask().translateWithOutput(
                    rawValue, GenericType.of(String.class),
                    new ImmutableTypedResult<>((newValue) -> newArray[finalI] = newValue));
        }

        complete(newArray);
    }

    @Override
    public int size() {
        return getTask().getObject().length;
    }

    @Override
    public TranslatorHandlerFacade<String[], String[]> getFacade() {
        return StringArraysSerializerHandlerFacade.getInstance();
    }

    public static class StringArraysSerializerHandlerFacade implements SerializerHandlerFacade<String[], String[]> {
        private StringArraysSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final StringArraysSerializerHandlerFacade INSTANCE = new StringArraysSerializerHandlerFacade();
        }

        public static StringArraysSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<String[], String[]> newHandler(SerializerTask<String[], String[]> task) {
            return new StringArraysSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<String[], String[]> task) {
            return true;
        }

        @Override
        public GenericType<?> getInputType() {
            return GenericType.of(String[].class, String.class);
        }

        @Override
        public GenericType<?> getOutputType() {
            return GenericType.of(String[].class, String.class);
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

    }
}

package me.tr.jgot.serializer.handlers.impls.containers.arrays;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.results.ImmutableTypedResult;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.serializer.handlers.impls.containers.ContainerSerializerHandler;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

public class ShortArraysSerializerHandler extends ContainerSerializerHandler<short[], short[]> {

    private ShortArraysSerializerHandler(SerializerTask<short[], short[]> task) {
        super(task);
    }

    @Override
    public void handleContainer() {
        short[] rawArray = getTask().getObject();
        short[] newArray = new short[rawArray.length];

        for (int i = 0; i < rawArray.length; i++) {
            int finalI = i;
            short rawValue = rawArray[finalI];

            getTask().translateWithOutput(
                    rawValue, GenericType.of(short.class),
                    new ImmutableTypedResult<>((newValue) -> newArray[finalI] = newValue));
        }

        complete(newArray);
    }


    @Override
    public int size() {
        return getTask().getObject().length;
    }

    @Override
    public TranslatorHandlerFacade<short[], short[]> getFacade() {
        return ShortArraysSerializerHandlerFacade.getInstance();
    }

    public static class ShortArraysSerializerHandlerFacade implements SerializerHandlerFacade<short[], short[]> {
        private ShortArraysSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final ShortArraysSerializerHandlerFacade INSTANCE = new ShortArraysSerializerHandlerFacade();
        }

        public static ShortArraysSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<short[], short[]> newHandler(SerializerTask<short[], short[]> task) {
            return new ShortArraysSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<short[], short[]> task) {
            return true;
        }

        @Override
        public GenericType<?> getInputType() {
            return GenericType.of(short[].class, short.class);
        }

        @Override
        public GenericType<?> getOutputType() {
            return GenericType.of(short[].class, short.class);
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

    }
}

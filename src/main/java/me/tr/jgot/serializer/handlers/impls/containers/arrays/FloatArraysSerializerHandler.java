package me.tr.jgot.serializer.handlers.impls.containers.arrays;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.results.ImmutableTypedResult;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.serializer.handlers.impls.containers.ContainerSerializerHandler;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

public class FloatArraysSerializerHandler extends ContainerSerializerHandler<float[], float[]> {

    private FloatArraysSerializerHandler(SerializerTask<float[], float[]> task) {
        super(task);
    }

    @Override
    public void handleContainer() {
        float[] rawArray = getTask().getObject();
        float[] newArray = new float[rawArray.length];

        for (int i = 0; i < rawArray.length; i++) {
            int finalI = i;
            float rawValue = rawArray[finalI];

            getTask().translateWithOutput(
                    rawValue, GenericType.of(float.class),
                    new ImmutableTypedResult<>((newValue) -> newArray[finalI] = newValue));
        }

        complete(newArray);
    }


    @Override
    public int size() {
        return getTask().getObject().length;
    }

    @Override
    public TranslatorHandlerFacade<float[], float[]> getFacade() {
        return FloatArraysSerializerHandlerFacade.getInstance();
    }

    public static class FloatArraysSerializerHandlerFacade implements SerializerHandlerFacade<float[], float[]> {
        private FloatArraysSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final FloatArraysSerializerHandlerFacade INSTANCE = new FloatArraysSerializerHandlerFacade();
        }

        public static FloatArraysSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<float[], float[]> newHandler(SerializerTask<float[], float[]> task) {
            return new FloatArraysSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<float[], float[]> task) {
            return true;
        }

        @Override
        public GenericType<?> getInputType() {
            return GenericType.of(float[].class, float.class);
        }

        @Override
        public GenericType<?> getOutputType() {
            return GenericType.of(float[].class, float.class);
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

    }
}

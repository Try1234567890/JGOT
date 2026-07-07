package me.tr.jgot.serializer.handlers.impls.containers.arrays;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.results.ImmutableTypedResult;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.serializer.handlers.impls.containers.ContainerSerializerHandler;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

public class DoubleArraysSerializerHandler extends ContainerSerializerHandler<double[], double[]> {

    private DoubleArraysSerializerHandler(SerializerTask<double[], double[]> task) {
        super(task);
    }

    @Override
    public void handleContainer() {
        double[] rawArray = getTask().getObject();
        double[] newArray = new double[rawArray.length];

        for (int i = 0; i < rawArray.length; i++) {
            int finalI = i;
            double rawValue = rawArray[finalI];

            getTask().translateWithOutput(
                    rawValue, GenericType.of(double.class),
                    new ImmutableTypedResult<>((newValue) -> newArray[finalI] = newValue));
        }

        complete(newArray);
    }


    @Override
    public int size() {
        return getTask().getObject().length;
    }

    @Override
    public TranslatorHandlerFacade<double[], double[]> getFacade() {
        return DoubleArraysSerializerHandlerFacade.getInstance();
    }

    public static class DoubleArraysSerializerHandlerFacade implements SerializerHandlerFacade<double[], double[]> {
        private DoubleArraysSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final DoubleArraysSerializerHandlerFacade INSTANCE = new DoubleArraysSerializerHandlerFacade();
        }

        public static DoubleArraysSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<double[], double[]> newHandler(SerializerTask<double[], double[]> task) {
            return new DoubleArraysSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<double[], double[]> task) {
            return true;
        }

        @Override
        public GenericType<?> getInputType() {
            return GenericType.of(double[].class, double.class);
        }

        @Override
        public GenericType<?> getOutputType() {
            return GenericType.of(double[].class, double.class);
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

    }
}

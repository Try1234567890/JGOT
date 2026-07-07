package me.tr.jgot.serializer.handlers.impls.containers.arrays;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.results.ImmutableTypedResult;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.serializer.handlers.impls.containers.ContainerSerializerHandler;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.lang.reflect.Array;

public class ObjectArraysSerializerHandler extends ContainerSerializerHandler<Object[], Object[]> {

    private ObjectArraysSerializerHandler(SerializerTask<Object[], Object[]> task) {
        super(task);
    }

    @SuppressWarnings("unchecked")
    @Override
    public void handleContainer() {
        Object[] rawArray = getTask().getObject();
        int len = Array.getLength(rawArray);

        // Retrieve the index 0 from the output type
        // that correspond to the array component type
        // if not found, create an array of object.
        GenericType<Object> componentType = (GenericType<Object>) getTask().getOutputType().getArgumentAtOrDefault(0, Object.class);
        Object newArray = Array.newInstance(componentType.getTypeClass(), len);

        for (int i = 0; i < len; i++) {
            int finalI = i;
            Object rawValue = rawArray[finalI];

            getTask().translate(
                    rawValue, new ImmutableTypedResult<>((newValue) -> Array.set(newArray, finalI, newValue)));
        }

        complete((Object[]) newArray);
    }

    @Override
    public int size() {
        return getTask().getObject().length;
    }


    @Override
    public TranslatorHandlerFacade<Object[], Object[]> getFacade() {
        return ObjectArraysSerializerHandlerFacade.getInstance();
    }

    public static class ObjectArraysSerializerHandlerFacade implements SerializerHandlerFacade<Object[], Object[]> {
        private ObjectArraysSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final ObjectArraysSerializerHandlerFacade INSTANCE = new ObjectArraysSerializerHandlerFacade();
        }

        public static ObjectArraysSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Object[], Object[]> newHandler(SerializerTask<Object[], Object[]> task) {
            return new ObjectArraysSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Object[], Object[]> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

        @Override
        public int priority() {
            // Decrease the priority by 1 to prioritize
            // the primitive arrays over this one.
            return -1;
        }
    }
}

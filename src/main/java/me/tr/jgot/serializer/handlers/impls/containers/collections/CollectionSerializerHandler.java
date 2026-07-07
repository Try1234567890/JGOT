package me.tr.jgot.serializer.handlers.impls.containers.collections;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.results.TypedResult;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.serializer.handlers.impls.containers.ContainerSerializerHandler;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.Collection;

public class CollectionSerializerHandler extends ContainerSerializerHandler<Collection<Object>, Collection<Object>> {

    private CollectionSerializerHandler(SerializerTask<Collection<Object>, Collection<Object>> task) {
        super(task);
    }

    @Override
    public void handleContainer() {
        Collection<Object> rawColl = getObject();
        Collection<Object> newColl = newInstanceOfOutputType();

        // Retrieve the index 0 from the output type
        // that correspond to the collection component type
        GenericType<?> componentType = getTask().getOutputType().getArgumentAtOrDefault(0, Object.class);

        for (Object rawValue : rawColl) {
            getTask().translate(rawValue, componentType, new TypedResult<>(newColl::add));
        }

        complete(newColl);
    }

    @Override
    public int size() {
        return getObject().size();
    }

    @Override
    public TranslatorHandlerFacade<Collection<Object>, Collection<Object>> getFacade() {
        return CollectionSerializerHandlerFacade.getInstance();
    }

    public static class CollectionSerializerHandlerFacade implements SerializerHandlerFacade<Collection<Object>, Collection<Object>> {
        private CollectionSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final CollectionSerializerHandlerFacade INSTANCE = new CollectionSerializerHandlerFacade();
        }

        public static CollectionSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Collection<Object>, Collection<Object>> newHandler(SerializerTask<Collection<Object>, Collection<Object>> task) {
            return new CollectionSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Collection<Object>,
                Collection<Object>> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }
    }
}
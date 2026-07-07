package me.tr.jgot.serializer.handlers.impls.containers.maps;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.results.ImmutableTypedResult;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.serializer.handlers.impls.containers.ContainerSerializerHandler;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.lang.reflect.Type;
import java.util.Map;

public class MapSerializerHandler extends ContainerSerializerHandler<Map<Object, Object>, Map<Object, Object>> {

    private MapSerializerHandler(SerializerTask<Map<Object, Object>, Map<Object, Object>> task) {
        super(task);
    }

    @Override
    public void handleContainer() {
        GenericType<Map<Object, Object>> outType = getTask().getOutputType();
        GenericType<Map.Entry<Object, Object>> entryType = GenericType.of(
                (Type) Map.Entry.class,
                outType.getArgumentAtOrDefault(0, Object.class).getTypeClass(),
                outType.getArgumentAtOrDefault(1, Object.class).getTypeClass()
        );
        Map<Object, Object> newMap = getTask().getSystems().getInstancer().newInstance(getTask().getOutputType());

        for (Map.Entry<Object, Object> rawEntry : getTask().getObject().entrySet()) {

            /* Use the MapEntrySerializerHandlerFacade facade directly
             * to avoid the overhead generated from the handler search.
             */
            MapEntrySerializerHandler.MapEntrySerializerHandlerFacade.getInstance().newHandler(
                    getTask().createWithOutput(
                            rawEntry, entryType,
                            new ImmutableTypedResult<>((newEntry) -> newMap.put(newEntry.getKey(), newEntry.getValue()))
                    )
            ).handle();

        }

        complete(newMap);
    }

    @Override
    public int size() {
        return getTask().getObject().size();
    }

    @Override
    public TranslatorHandlerFacade<Map<Object, Object>, Map<Object, Object>> getFacade() {
        return MapSerializerHandlerFacade.getInstance();
    }

    public static class MapSerializerHandlerFacade
            implements SerializerHandlerFacade<Map<Object, Object>, Map<Object, Object>> {
        private MapSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final MapSerializerHandlerFacade INSTANCE = new MapSerializerHandlerFacade();
        }

        public static MapSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Map<Object, Object>, Map<Object, Object>> newHandler(
                SerializerTask<Map<Object, Object>, Map<Object, Object>> task
        ) {
            return new MapSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Map<Object, Object>, Map<Object, Object>> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }
    }
}

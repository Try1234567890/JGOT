package me.tr.jgot.serializer.handlers.impls.containers.maps;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.results.ImmutableTypedResult;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.serializer.impls.iterative.ISerializerTask;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class MapEntrySerializerHandler extends SerializerHandler<Map.Entry<Object, Object>, Map.Entry<Object, Object>> {
    private static final SerializerTask<Object, Object> DEF_TASK =
            ISerializerTask.newTask(new Object(), GenericType.of(Object.class), null, null, null);

    private MapEntrySerializerHandler(SerializerTask<Map.Entry<Object, Object>, Map.Entry<Object, Object>> task) {
        super(task);
    }

    @Override
    public void handle() {
        Map.Entry<Object, Object> rawEntry = getTask().getObject();
        GenericType<?> keyType = getTask().getOutputArgumentAtOrDefault(0, Object.class);
        GenericType<?> valType = getTask().getOutputArgumentAtOrDefault(1, Object.class);

        CompletableFuture<Object> keyCompletable = new CompletableFuture<>();
        CompletableFuture<Object> valCompletable = new CompletableFuture<>();

        getTask().translateWithOutput(
                rawEntry.getKey(), keyType,
                new ImmutableTypedResult<>(keyCompletable::complete));

        getTask().translateWithOutput(
                rawEntry.getValue(), valType,
                new ImmutableTypedResult<>(valCompletable::complete));

        keyCompletable.thenAcceptBoth(valCompletable, (key, value) -> complete(Map.entry(key, value)));
    }

    @Override
    public TranslatorHandlerFacade<Map.Entry<Object, Object>, Map.Entry<Object, Object>> getFacade() {
        return MapEntrySerializerHandlerFacade.getInstance();
    }

    public static class MapEntrySerializerHandlerFacade
            implements SerializerHandlerFacade<Map.Entry<Object, Object>, Map.Entry<Object, Object>> {
        private MapEntrySerializerHandlerFacade() {
        }

        private record Holder() {
            private static final MapEntrySerializerHandlerFacade INSTANCE = new MapEntrySerializerHandlerFacade();
        }

        public static MapEntrySerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Map.Entry<Object, Object>, Map.Entry<Object, Object>> newHandler(
                SerializerTask<Map.Entry<Object, Object>, Map.Entry<Object, Object>> task
        ) {
            return new MapEntrySerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Map.Entry<Object, Object>, Map.Entry<Object, Object>> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }
    }
}

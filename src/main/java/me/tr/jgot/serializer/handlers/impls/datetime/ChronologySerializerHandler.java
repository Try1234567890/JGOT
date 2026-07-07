package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.time.chrono.Chronology;

public class ChronologySerializerHandler extends SerializerHandler<Chronology, String> {

    private ChronologySerializerHandler(SerializerTask<Chronology, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        String id = getObject().getId();
        complete(id);
    }

    @Override
    public ChronologySerializerHandlerFacade getFacade() {
        return ChronologySerializerHandlerFacade.getInstance();
    }


    public static class ChronologySerializerHandlerFacade implements SerializerHandlerFacade<Chronology, String> {
        private ChronologySerializerHandlerFacade() {
        }

        private record Holder() {
            private static final ChronologySerializerHandlerFacade INSTANCE = new ChronologySerializerHandlerFacade();
        }

        public static ChronologySerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Chronology, String> newHandler(SerializerTask<Chronology, String> task) {
            return new ChronologySerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Chronology, String> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

        @Override
        public int priority() {
            return SerializerHandlerFacade.super.priority();
        }
    }
}
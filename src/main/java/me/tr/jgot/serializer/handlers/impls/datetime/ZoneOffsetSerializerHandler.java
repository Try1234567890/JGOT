package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.time.ZoneOffset;

public class ZoneOffsetSerializerHandler extends SerializerHandler<ZoneOffset, String> {

    private ZoneOffsetSerializerHandler(SerializerTask<ZoneOffset, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        String id = getObject().getId();
        complete(id);
    }

    @Override
    public ZoneOffsetSerializerHandlerFacade getFacade() {
        return ZoneOffsetSerializerHandlerFacade.getInstance();
    }


    public static class ZoneOffsetSerializerHandlerFacade implements SerializerHandlerFacade<ZoneOffset, String> {
        private ZoneOffsetSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final ZoneOffsetSerializerHandlerFacade INSTANCE = new ZoneOffsetSerializerHandlerFacade();
        }

        public static ZoneOffsetSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<ZoneOffset, String> newHandler(SerializerTask<ZoneOffset, String> task) {
            return new ZoneOffsetSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<ZoneOffset, String> task) {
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
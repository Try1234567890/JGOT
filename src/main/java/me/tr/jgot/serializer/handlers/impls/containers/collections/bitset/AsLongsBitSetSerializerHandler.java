package me.tr.jgot.serializer.handlers.impls.containers.collections.bitset;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.BitSet;

public class AsLongsBitSetSerializerHandler extends SerializerHandler<BitSet, long[]> {

    private AsLongsBitSetSerializerHandler(SerializerTask<BitSet, long[]> task) {
        super(task);
    }


    @Override
    public void handle() {
        long[] longs = getObject().toLongArray();
        complete(longs);
    }

    @Override
    public AsLongsBitSetSerializerHandlerFacade getFacade() {
        return AsLongsBitSetSerializerHandlerFacade.getInstance();
    }


    public static class AsLongsBitSetSerializerHandlerFacade implements SerializerHandlerFacade<BitSet, long[]> {
        private AsLongsBitSetSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final AsLongsBitSetSerializerHandlerFacade INSTANCE = new AsLongsBitSetSerializerHandlerFacade();
        }

        public static AsLongsBitSetSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<BitSet, long[]> newHandler(SerializerTask<BitSet, long[]> task) {
            return new AsLongsBitSetSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<BitSet, long[]> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

        @Override
        public int priority() {
            // Decrease by one the priority to ensure that this
            // handler is not chosen over the annotation-specialized ones
            return -1;
        }
    }
}
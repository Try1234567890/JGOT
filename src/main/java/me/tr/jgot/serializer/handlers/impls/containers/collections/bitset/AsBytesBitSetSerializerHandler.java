package me.tr.jgot.serializer.handlers.impls.containers.collections.bitset;

import me.tr.jgot.annotations.translators.handlers.AsBytes;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.BitSet;

public class AsBytesBitSetSerializerHandler extends SerializerHandler<BitSet, byte[]> {

    private AsBytesBitSetSerializerHandler(SerializerTask<BitSet, byte[]> task) {
        super(task);
    }


    @Override
    public void handle() {
        byte[] bytes = getObject().toByteArray();
        complete(bytes);
    }

    @Override
    public AsBytesBitSetSerializerHandlerFacade getFacade() {
        return AsBytesBitSetSerializerHandlerFacade.getInstance();
    }


    public static class AsBytesBitSetSerializerHandlerFacade implements SerializerHandlerFacade<BitSet, byte[]> {
        private AsBytesBitSetSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final AsBytesBitSetSerializerHandlerFacade INSTANCE = new AsBytesBitSetSerializerHandlerFacade();
        }

        public static AsBytesBitSetSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<BitSet, byte[]> newHandler(SerializerTask<BitSet, byte[]> task) {
            return new AsBytesBitSetSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<BitSet, byte[]> task) {
            return task.getSource().isAnnotationAssignable(AsBytes.class) != null;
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
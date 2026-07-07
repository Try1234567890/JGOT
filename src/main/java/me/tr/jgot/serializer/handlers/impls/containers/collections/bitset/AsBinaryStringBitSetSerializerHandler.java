package me.tr.jgot.serializer.handlers.impls.containers.collections.bitset;

import me.tr.jgot.annotations.translators.handlers.AsString;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.BitSet;

public class AsBinaryStringBitSetSerializerHandler extends SerializerHandler<BitSet, String> {

    private AsBinaryStringBitSetSerializerHandler(SerializerTask<BitSet, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        String string = getObject().toString();
        complete(string);
    }

    @Override
    public AsBinaryStringBitSetSerializerHandlerFacade getFacade() {
        return AsBinaryStringBitSetSerializerHandlerFacade.getInstance();
    }


    public static class AsBinaryStringBitSetSerializerHandlerFacade implements SerializerHandlerFacade<BitSet, String> {
        private AsBinaryStringBitSetSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final AsBinaryStringBitSetSerializerHandlerFacade INSTANCE = new AsBinaryStringBitSetSerializerHandlerFacade();
        }

        public static AsBinaryStringBitSetSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<BitSet, String> newHandler(SerializerTask<BitSet, String> task) {
            return new AsBinaryStringBitSetSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<BitSet, String> task) {
            return task.getSource().isAnnotationAssignable(AsString.class) != null;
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
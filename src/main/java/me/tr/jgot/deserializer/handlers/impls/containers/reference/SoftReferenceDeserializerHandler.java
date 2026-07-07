package me.tr.jgot.deserializer.handlers.impls.containers.reference;

import me.tr.jgot.deserializer.DeserializerTask;
import me.tr.jgot.deserializer.handlers.DeserializerHandler;
import me.tr.jgot.deserializer.handlers.DeserializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;

public class SoftReferenceDeserializerHandler extends ReferenceDeserializerHandler<SoftReference<?>> {

    private SoftReferenceDeserializerHandler(DeserializerTask<Object, SoftReference<?>> task) {
        super(task);
    }

    @Override
    public void handle() {
        ReferenceQueue<Object> queue = getQueue();
        SoftReference<?> reference = new SoftReference<>(getObject(), queue);
        complete(reference);
    }

    @Override
    public TranslatorHandlerFacade<Object, SoftReference<?>> getFacade() {
        return SoftReferenceDeserializerHandlerFacade.getInstance();
    }

    public static class SoftReferenceDeserializerHandlerFacade implements DeserializerHandlerFacade<Object, SoftReference<?>> {
        private SoftReferenceDeserializerHandlerFacade() {
        }

        private record Holder() {
            private static final SoftReferenceDeserializerHandlerFacade INSTANCE = new SoftReferenceDeserializerHandlerFacade();
        }

        public static SoftReferenceDeserializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public DeserializerHandler<Object, SoftReference<?>> newHandler(DeserializerTask<Object, SoftReference<?>> task) {
            return new SoftReferenceDeserializerHandler(task);
        }

        @Override
        public boolean canHandle(DeserializerTask<Object, SoftReference<?>> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

        @Override
        public int priority() {
            return DeserializerHandlerFacade.super.priority();
        }
    }
}

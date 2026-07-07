package me.tr.jgot.deserializer.handlers.impls.containers.reference;

import me.tr.jgot.deserializer.DeserializerTask;
import me.tr.jgot.deserializer.handlers.DeserializerHandler;
import me.tr.jgot.deserializer.handlers.DeserializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;

public class PhantomReferenceDeserializerHandler extends ReferenceDeserializerHandler<PhantomReference<?>> {

    private PhantomReferenceDeserializerHandler(DeserializerTask<Object, PhantomReference<?>> task) {
        super(task);
    }

    @Override
    public void handle() {
        ReferenceQueue<Object> queue = getQueue();
        PhantomReference<?> reference = new PhantomReference<>(getObject(), queue);
        complete(reference);
    }

    @Override
    public TranslatorHandlerFacade<Object, PhantomReference<?>> getFacade() {
        return PhantomReferenceDeserializerHandlerFacade.getInstance();
    }

    public static class PhantomReferenceDeserializerHandlerFacade implements DeserializerHandlerFacade<Object, PhantomReference<?>> {
        private PhantomReferenceDeserializerHandlerFacade() {
        }

        private record Holder() {
            private static final PhantomReferenceDeserializerHandlerFacade INSTANCE = new PhantomReferenceDeserializerHandlerFacade();
        }

        public static PhantomReferenceDeserializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public DeserializerHandler<Object, PhantomReference<?>> newHandler(DeserializerTask<Object, PhantomReference<?>> task) {
            return new PhantomReferenceDeserializerHandler(task);
        }

        @Override
        public boolean canHandle(DeserializerTask<Object, PhantomReference<?>> task) {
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

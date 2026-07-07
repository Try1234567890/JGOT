package me.tr.jgot.deserializer.handlers.impls.containers.reference;

import me.tr.jgot.deserializer.DeserializerTask;
import me.tr.jgot.deserializer.handlers.DeserializerHandler;
import me.tr.jgot.deserializer.handlers.DeserializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

public class WeakReferenceDeserializerHandler extends ReferenceDeserializerHandler<WeakReference<?>> {

    private WeakReferenceDeserializerHandler(DeserializerTask<Object, WeakReference<?>> task) {
        super(task);
    }

    @Override
    public void handle() {
        ReferenceQueue<Object> queue = getQueue();
        WeakReference<?> reference = new WeakReference<>(getObject(), queue);
        complete(reference);
    }

    @Override
    public TranslatorHandlerFacade<Object, WeakReference<?>> getFacade() {
        return WeakReferenceDeserializerHandlerFacade.getInstance();
    }

    public static class WeakReferenceDeserializerHandlerFacade implements DeserializerHandlerFacade<Object, WeakReference<?>> {
        private WeakReferenceDeserializerHandlerFacade() {
        }

        private record Holder() {
            private static final WeakReferenceDeserializerHandlerFacade INSTANCE = new WeakReferenceDeserializerHandlerFacade();
        }

        public static WeakReferenceDeserializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public DeserializerHandler<Object, WeakReference<?>> newHandler(DeserializerTask<Object, WeakReference<?>> task) {
            return new WeakReferenceDeserializerHandler(task);
        }

        @Override
        public boolean canHandle(DeserializerTask<Object, WeakReference<?>> task) {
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

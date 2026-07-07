package me.tr.jgot.deserializer.handlers.impls.containers.reference;

import me.tr.jgot.annotations.translators.handlers.reference.ReferenceQueueInfo;
import me.tr.jgot.beans.components.fields.GenericField;
import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.deserializer.DeserializerTask;
import me.tr.jgot.deserializer.handlers.DeserializerHandler;
import me.tr.jgot.deserializer.handlers.DeserializerHandlerFacade;
import me.tr.jgot.deserializer.handlers.impls.containers.ContainerDeserializerHandler;
import me.tr.jgot.exceptions.SerializationException;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.Optional;

public class ReferenceDeserializerHandler<OUT extends Reference<?>> extends ContainerDeserializerHandler<Object, OUT> {

    protected ReferenceDeserializerHandler(DeserializerTask<Object, OUT> task) {
        super(task);
    }


    @Override
    public void handleContainer() {
        Reference<?> ref = newInstanceOfOutputType(
                Map.of(
                        "referent", getObject(),
                        "queue", getQueue()
                )
        );
        complete((OUT) ref);
    }

    @Override
    public int size(OUT res) {
        return res.get() == null ? 0 : 1;
    }

    protected ReferenceQueue<Object> getQueue() {
        Optional<ReferenceQueueInfo> maybeAnnQueue = getSource().getAssignableAnnotation(ReferenceQueueInfo.class);

        if (maybeAnnQueue.isPresent()) {
            ReferenceQueueInfo annQueue = maybeAnnQueue.get();
            return getQueue(annQueue);
        }

        return null;
    }

    @SuppressWarnings("unchecked")
    private ReferenceQueue<Object> getQueue(ReferenceQueueInfo queueInfo) {
        String fieldName = queueInfo.fieldName();
        Class<?> cls = queueInfo.fieldClass();
        GenericField field = getField(fieldName, cls);
        GenericType<?> fieldType = field.getType();

        if (fieldType.isAssignableFrom(ReferenceQueue.class)) {
            throw new SerializationException("The Queue-Field for reference task " + getTask() + " with name \"" + fieldName + "\"" +
                    " in class " + cls.getName() + " is not of ReferenceQueue type.");
        }

        fieldType.getArgumentAt(0)
                .ifPresentOrElse(arg -> arg.isAssignableFrom(getObjectType()), () -> {
                    throw new SerializationException("Cannot check the argument at index 0 of field type " + fieldType);
                });

        return (ReferenceQueue<Object>) field.getValue();
    }

    private GenericField getField(String fieldName, Class<?> cls) {
        try {
            Field field = cls.getDeclaredField(fieldName);
            return GenericField.ofStatic(field);
        } catch (Throwable throwable) {
            throw new SerializationException("The Queue-Field for reference task " + getTask() + " with name \"" + fieldName + "\"" +
                    " in class " + cls.getName() + " is not found.", throwable);
        }
    }

    @Override
    public TranslatorHandlerFacade<Object, OUT> getFacade() {
        return null;
    }

    public static class ReferenceDeserializerHandlerFacade implements DeserializerHandlerFacade<Object, Reference<?>> {
        private ReferenceDeserializerHandlerFacade() {
        }

        private record Holder() {
            private static final ReferenceDeserializerHandlerFacade INSTANCE = new ReferenceDeserializerHandlerFacade();
        }

        public static ReferenceDeserializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public DeserializerHandler<Object, Reference<?>> newHandler(DeserializerTask<Object, Reference<?>> task) {
            return new ReferenceDeserializerHandler<>(task);
        }

        @Override
        public boolean canHandle(DeserializerTask<Object, Reference<?>> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

        @Override
        public int priority() {
            // Lower priority to allow specific-implementation
            // handlers to be checked first
            return -1;
        }
    }
}
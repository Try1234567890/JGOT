package me.tr.jgot.deserializer.impls.iterative;

import me.tr.jgot.beans.components.type.TypeReference;
import me.tr.jgot.deserializer.Deserializer;
import me.tr.jgot.exceptions.DeserializationException;
import me.tr.utilities.validators.Preconditions;

import java.util.ArrayDeque;
import java.util.Deque;

public class IDeserializer implements Deserializer {
    private final DeserializerOptions options;

    public IDeserializer(DeserializerOptions options) {
        this.options = options;
    }

    public IDeserializer() {
        this.options = new DeserializerOptions();
    }

    @Override
    public DeserializerOptions getOptions() {
        return options;
    }

    @Override
    public <T> T deserialize(Object object, TypeReference<T> reference) {
        Preconditions.parameterNotNull(reference, "reference");

        Deque<IDeserializerTask<?, ?>> tasks = new ArrayDeque<>();
        IDeserializerTask<Object, T> root = IDeserializerTask.newTask(object, reference.getType(), this, tasks);
        tasks.push(root);

        try {
            while (!tasks.isEmpty()) {
                IDeserializerTask<?, ?> current = tasks.pop();

                current.resolveIterative();
            }

            return root.getResultReference();
        } catch (Throwable t) {
            throw new DeserializationException("An error occurs while deserializing " + root + ". Task remaining: " + tasks.size(), t);
        }
    }

    @Override
    public String toString() {
        return "Iterative Deserializer with options " + options;
    }
}

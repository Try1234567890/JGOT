package me.tr.jgot.serializer.impls.iterative;

import me.tr.jgot.beans.components.type.TypeReference;
import me.tr.jgot.exceptions.SerializationException;
import me.tr.jgot.serializer.Serializer;
import me.tr.utilities.validators.Preconditions;

import java.util.ArrayDeque;
import java.util.Deque;

public class ISerializer implements Serializer {
    private final SerializerOptions options;

    public ISerializer(SerializerOptions options) {
        this.options = Preconditions.simpleNotNull(options, new SerializerOptions());
    }

    public ISerializer() {
        this(new SerializerOptions());
    }

    @Override
    public SerializerOptions getOptions() {
        return options;
    }

    @Override
    public <T> T serialize(Object object, TypeReference<T> reference) {
        Preconditions.parameterNotNull(reference, "reference");

        Deque<ISerializerTask<?, ?>> tasks = new ArrayDeque<>();
        ISerializerTask<Object, Object> root = ISerializerTask.newTask(object, this, tasks);
        tasks.push(root);

        try {
            while (!tasks.isEmpty()) {
                ISerializerTask<?, ?> current = tasks.pop();

                current.resolveIterative();
            }

            return root.verifyAndGetResult(reference.getType());
        } catch (Throwable t) {
            throw new SerializationException("An error occurs while serializing " + root + ". Remaining Tasks: " + tasks.size(), t);
        }
    }

    @Override
    public String toString() {
        return "Iterative Serializer with options " + options;
    }
}

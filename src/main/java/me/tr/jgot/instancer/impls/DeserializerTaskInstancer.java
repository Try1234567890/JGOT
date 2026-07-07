package me.tr.jgot.instancer.impls;

import me.tr.jgot.deserializer.DeserializerTask;
import me.tr.jgot.exceptions.InstancerException;
import me.tr.jgot.instancer.DeserializerTaskInstancerTask;
import me.tr.utilities.validators.Preconditions;

import java.util.Map;

public class DeserializerTaskInstancer<T> extends GenericInstancer<T> {
    private final DeserializerTask<?, T> task;

    public DeserializerTaskInstancer(DeserializerTask<?, T> task) {
        this.task = Preconditions.simpleNotNull(task, "task");
    }

    public DeserializerTask<?, T> getTask() {
        return task;
    }

    public T newInstance(Map<String, Object> rawArguments) throws InstancerException {
        return newInstance(getTask().getOutputType(), rawArguments);
    }

    @Override
    public T newInstance(Class<T> cls, Map<String, Object> rawArguments) throws InstancerException {
        DeserializerTaskInstancerTask<T> task = new DeserializerTaskInstancerTask<>(cls, rawArguments, getTask());
        return newInstance(task);
    }
}
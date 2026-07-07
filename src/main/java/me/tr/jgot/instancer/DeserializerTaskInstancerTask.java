package me.tr.jgot.instancer;

import me.tr.jgot.deserializer.DeserializerTask;
import me.tr.utilities.validators.Preconditions;

import java.util.Map;

public class DeserializerTaskInstancerTask<T> extends InstancerTask<T> {
    private final DeserializerTask<?, T> task;

    public DeserializerTaskInstancerTask(Class<T> toInstance,
                                         Map<String, Object> rawArguments,
                                         DeserializerTask<?, T> task) {
        super(toInstance, task.getTranslator(), rawArguments);
        this.task = Preconditions.simpleNotNull(task, "task");
    }

    public DeserializerTask<?, T> getTask() {
        return task;
    }

    @Override
    public String toString() {
        return "InstancerTask[" +
                "ToInstance: " + getToInstance() +
                ", Deserializer: " + getDeserializer() +
                ", Arguments: " + getArguments() +
                ", Result: " + getResult() +
                ", Task: " + task +
                ']';

    }
}

package me.tr.jgot.instancer.strategies;

import me.tr.jgot.instancer.InstancerTask;

public abstract class InstanceStrategy<T> {
    private final InstancerTask<T> task;

    protected InstanceStrategy(InstancerTask<T> task) {
        this.task = task;
    }

    public InstancerTask<T> getTask() {
        return task;
    }

    public abstract void apply();

    public T applyAndGet() {
        apply();
        return task.getResultReference();
    }

    @Override
    public String toString() {
        return getClass().getSimpleName();
    }
}

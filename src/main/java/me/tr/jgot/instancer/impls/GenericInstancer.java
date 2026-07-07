package me.tr.jgot.instancer.impls;

import me.tr.jgot.exceptions.InstancerException;
import me.tr.jgot.instancer.Instancer;
import me.tr.jgot.instancer.InstancerTask;
import me.tr.jgot.instancer.strategies.InstanceStrategies;
import me.tr.jgot.instancer.strategies.InstanceStrategy;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class GenericInstancer<T> implements Instancer<T> {

    @Override
    public T newInstance(Class<T> cls, Map<String, Object> rawArguments) throws InstancerException {
        InstancerTask<T> task = InstancerTask.iterative(cls, rawArguments);
        return newInstance(task);
    }

    static <T> T newInstance(InstancerTask<T> task) {
        Set<InstancerException> exs = new HashSet<>();

        List<InstanceStrategy<T>> strategies = InstanceStrategies.getStrategiesFor(task);

        for (InstanceStrategy<T> strategy : strategies) {
            try {
                return strategy.applyAndGet();
            } catch (Throwable t) {
                exs.add(new InstancerException("An error occurs while instancing " + task + " with " + strategy, t));
            }
        }

        InstancerException ex = new InstancerException("All tentative to instance " + task + " failed.");

        for (InstancerException ie : exs) {
            ex.addSuppressed(ie);
        }

        throw ex;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName();
    }
}
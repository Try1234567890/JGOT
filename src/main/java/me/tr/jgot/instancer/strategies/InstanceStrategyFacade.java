package me.tr.jgot.instancer.strategies;

import me.tr.jgot.instancer.InstancerTask;
import me.tr.jgot.utility.priority.Prioritized;

import java.util.Optional;

public interface InstanceStrategyFacade extends Prioritized<InstanceStrategyFacade> {

    /**
     * Retrieves a new {@link InstanceStrategy} instance if the
     * strategy can handle the {@code task}, otherwise an {@link Optional#empty()} is returned.
     *
     * @param task The task to instance.
     * @return An optional object of the {@link InstanceStrategy};
     * @param <T> The class type to instance.
     */
    <T> Optional<? extends InstanceStrategy<T>> retrieve(InstancerTask<T> task);


}

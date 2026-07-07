package me.tr.jgot.instancer.strategies.defaults;

import me.tr.jgot.annotations.instancer.Initialize;
import me.tr.jgot.beans.components.executable.constructor.GenericConstructor;
import me.tr.jgot.instancer.InstancerTask;
import me.tr.jgot.instancer.strategies.InstanceStrategy;
import me.tr.jgot.instancer.strategies.InstanceStrategyFacade;
import me.tr.jgot.utility.priority.Prioritized;
import me.tr.jgot.utility.priority.RunAfter;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AnnotatedConstructorsStrategyFacade implements InstanceStrategyFacade, RunAfter<InstanceStrategyFacade> {
    public static final AnnotatedConstructorsStrategyFacade INSTANCE = new AnnotatedConstructorsStrategyFacade();

    private AnnotatedConstructorsStrategyFacade() {

    }

    @Override
    public <T> Optional<? extends InstanceStrategy<T>> retrieve(InstancerTask<T> task) {
        Class<T> toInstance = task.getToInstance();
        List<GenericConstructor<?>> candidates = new ArrayList<>();

        for (var rawConstructor : toInstance.getDeclaredConstructors()) {
            GenericConstructor<?> constructor = new GenericConstructor<>(rawConstructor);

            if (!constructor.hasAnnotation(Initialize.class)) {
                // Skip constructors without @Initialize.
                continue;
            }

            candidates.add(constructor);

        }

        return candidates.isEmpty() ? Optional.empty() : Optional.of(new ConstructorsStrategy<>(task, candidates));
    }

    @Override
    public Prioritized<InstanceStrategyFacade> runAfter() {
        return RecordStrategy.RecordStrategyFacade.INSTANCE;
    }
}

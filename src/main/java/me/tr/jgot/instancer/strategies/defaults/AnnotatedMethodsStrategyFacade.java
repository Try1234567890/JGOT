package me.tr.jgot.instancer.strategies.defaults;

import me.tr.jgot.annotations.instancer.Initialize;
import me.tr.jgot.beans.components.executable.method.GenericMethod;
import me.tr.jgot.beans.components.executable.method.TypedMethod;
import me.tr.jgot.instancer.InstancerTask;
import me.tr.jgot.instancer.strategies.InstanceStrategy;
import me.tr.jgot.instancer.strategies.InstanceStrategyFacade;
import me.tr.jgot.utility.priority.Prioritized;
import me.tr.jgot.utility.priority.RunAfter;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AnnotatedMethodsStrategyFacade implements InstanceStrategyFacade, RunAfter<InstanceStrategyFacade> {
    public static final AnnotatedMethodsStrategyFacade INSTANCE = new AnnotatedMethodsStrategyFacade();

    private AnnotatedMethodsStrategyFacade() {

    }

    @Override
    public <T> Optional<? extends InstanceStrategy<T>> retrieve(InstancerTask<T> task) {
        Class<T> toInstance = task.getToInstance();
        List<TypedMethod<T>> candidates = new ArrayList<>();

        for (var rawMethod : toInstance.getDeclaredMethods()) {
            Optional<TypedMethod<T>> maybeInstanceMethod = GenericMethod.canBeAnInstanceMethod(rawMethod, task.getToInstance());

            if (maybeInstanceMethod.isPresent()) {
                TypedMethod<T> instanceMethod = maybeInstanceMethod.get();
                if (!instanceMethod.hasAnnotation(Initialize.class)) {
                    // Skip methods without @Initialize
                    continue;
                }
                candidates.add(instanceMethod);
            }

        }

        return candidates.isEmpty() ? Optional.empty() : Optional.of(new MethodsStrategy<>(task, candidates));
    }

    @Override
    public Prioritized<InstanceStrategyFacade> runAfter() {
        return AnnotatedConstructorsStrategyFacade.INSTANCE;
    }
}

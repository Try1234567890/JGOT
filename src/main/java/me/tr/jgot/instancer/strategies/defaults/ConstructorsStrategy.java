package me.tr.jgot.instancer.strategies.defaults;

import me.tr.jgot.annotations.instancer.Initialize;
import me.tr.jgot.beans.components.executable.constructor.GenericConstructor;
import me.tr.jgot.exceptions.InstancerException;
import me.tr.jgot.instancer.InstancerTask;
import me.tr.jgot.instancer.strategies.InstanceStrategy;
import me.tr.jgot.instancer.strategies.InstanceStrategyFacade;
import me.tr.jgot.instancer.strategies.noparams.NoParametersConstructor;
import me.tr.jgot.utility.priority.Prioritized;
import me.tr.jgot.utility.priority.RunAfter;

import java.util.*;

public class ConstructorsStrategy<T> extends InstanceStrategy<T> {
    private final List<GenericConstructor<?>> candidates;

    /*package-protected to permit tot AnnotatedConstructors1Strategy to access.*/
    ConstructorsStrategy(InstancerTask<T> task,
                         List<GenericConstructor<?>> candidates) {
        super(task);
        this.candidates = candidates;
    }

    @SuppressWarnings("unchecked")
    @Override
    public void apply() {
        HashSet<InstancerException> exs = new HashSet<>();

        Class<T> toInstance = getTask().getToInstance();
        for (GenericConstructor<?> constructor : candidates) {
            try {
                Object[] args = getTask().getArguments().withValues(constructor.getParameters());
                Object newInstance = constructor.getInvoker().invoke(args);

                if (!toInstance.isAssignableFrom(newInstance.getClass())) {
                    throw new InstancerException("The instance created by " + constructor.toSimpleString() + ": " + newInstance.getClass() +
                            " is not assignable from the type that needs to be instanced: " + toInstance.getTypeName());
                }

                getTask().complete((T) newInstance);
                return;
            } catch (Throwable t) {
                exs.add(new InstancerException("Tentative to instance " + toInstance + " with " + constructor.toSimpleString() + " failed.", t));
            }
        }

        throw buildEx(exs);
    }

    private InstancerException buildEx(Set<InstancerException> exs) {
        InstancerException ex = new InstancerException("All tentative to instance " + getTask().getToInstance() + " with its constructors failed.");

        for (InstancerException ie : exs) {
            ex.addSuppressed(ie);
        }

        return ex;
    }

    public static class DefaultConstructorStrategyFacade implements InstanceStrategyFacade, RunAfter<InstanceStrategyFacade> {
        public static final DefaultConstructorStrategyFacade INSTANCE = new DefaultConstructorStrategyFacade();

        private DefaultConstructorStrategyFacade() {

        }

        @Override
        public <T> Optional<? extends InstanceStrategy<T>> retrieve(InstancerTask<T> task) {
            Class<T> toInstance = task.getToInstance();
            List<GenericConstructor<?>> candidates = new ArrayList<>();

            for (var rawConstructor : toInstance.getDeclaredConstructors()) {
                GenericConstructor<?> constructor = new GenericConstructor<>(rawConstructor);

                if (constructor.hasAnnotation(Initialize.class)) {
                    // Skip constructors with @Initialize because are
                    // handled by another strategy.
                    continue;
                }

                candidates.add(constructor);

            }

            return candidates.isEmpty() ? Optional.empty() : Optional.of(new ConstructorsStrategy<>(task, candidates));
        }

        @Override
        public Prioritized<InstanceStrategyFacade> runAfter() {
            return NoParametersConstructor.NoParametersConstructorFacade.INSTANCE;
        }
    }
}

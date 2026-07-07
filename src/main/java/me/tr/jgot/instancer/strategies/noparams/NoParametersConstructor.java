package me.tr.jgot.instancer.strategies.noparams;

import me.tr.jgot.beans.components.executable.constructor.GenericConstructor;
import me.tr.jgot.exceptions.InstancerException;
import me.tr.jgot.instancer.InstancerTask;
import me.tr.jgot.instancer.strategies.InstanceStrategy;
import me.tr.jgot.instancer.strategies.InstanceStrategyFacade;
import me.tr.jgot.instancer.strategies.defaults.AnnotatedMethodsStrategyFacade;
import me.tr.jgot.utility.priority.Prioritized;
import me.tr.jgot.utility.priority.RunAfter;

import java.lang.reflect.Constructor;
import java.util.Optional;

public class NoParametersConstructor<T> extends InstanceStrategy<T> {
    private final GenericConstructor<?> emptyConstructor;

    private NoParametersConstructor(InstancerTask<T> task,
                                    GenericConstructor<?> emptyConstructor) {
        super(task);
        this.emptyConstructor = emptyConstructor;
    }

    private static <T> Optional<NoParametersConstructor<T>> tryCreateWith(InstancerTask<T> task,
                                                                          Constructor<?> constructor) {
        if (constructor.getParameterCount() == 0) {
            NoParametersConstructor<T> strategy = new NoParametersConstructor<>(task, new GenericConstructor<>(constructor));
            return Optional.of(strategy);
        }

        return Optional.empty();
    }

    @SuppressWarnings("unchecked")
    @Override
    public void apply() {
        Class<T> toInstance = getTask().getToInstance();
        Object instance = emptyConstructor.getInvoker().invoke();

        if (!toInstance.isAssignableFrom(instance.getClass())) {
            throw new InstancerException("The instance created by " + emptyConstructor + ": " + instance.getClass() + " is not assignable from the " +
                    "type that needs to be instanced: " + toInstance.getTypeName());
        }

        getTask().complete((T) instance);
    }

    public static class NoParametersConstructorFacade implements InstanceStrategyFacade, RunAfter<InstanceStrategyFacade> {
        public static final NoParametersConstructorFacade INSTANCE = new NoParametersConstructorFacade();

        private NoParametersConstructorFacade() {
        }

        @Override
        public <T> Optional<? extends InstanceStrategy<T>> retrieve(InstancerTask<T> task) {
            Class<T> toInstance = task.getToInstance();
            for (var constructor : toInstance.getDeclaredConstructors()) {
                Optional<NoParametersConstructor<T>> instance = tryCreateWith(task, constructor);

                if (instance.isPresent())
                    return instance;

            }
            return Optional.empty();
        }

        @Override
        public Prioritized<InstanceStrategyFacade> runAfter() {
            return AnnotatedMethodsStrategyFacade.INSTANCE;
        }
    }
}

















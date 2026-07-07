package me.tr.jgot.instancer.strategies.noparams;

import me.tr.jgot.beans.components.executable.method.GenericMethod;
import me.tr.jgot.beans.components.executable.method.TypedMethod;
import me.tr.jgot.instancer.InstancerTask;
import me.tr.jgot.instancer.strategies.InstanceStrategy;
import me.tr.jgot.instancer.strategies.InstanceStrategyFacade;
import me.tr.jgot.utility.Logger;
import me.tr.jgot.utility.priority.Prioritized;
import me.tr.jgot.utility.priority.RunAfter;

import java.lang.reflect.Method;
import java.util.Optional;

public class NoParametersMethod<T> extends InstanceStrategy<T> {
    private final TypedMethod<T> emptyMethod;

    private NoParametersMethod(InstancerTask<T> task,
                               TypedMethod<T> emptyMethod) {
        super(task);
        this.emptyMethod = emptyMethod;
    }

    private static <T> Optional<NoParametersMethod<T>> tryCreateWith(InstancerTask<T> task,
                                                                     Method rawMethod) {
        Optional<TypedMethod<T>> maybeInstanceMethod = GenericMethod.canBeAnInstanceMethod(rawMethod, task.getToInstance());
        if (maybeInstanceMethod.isEmpty()) return Optional.empty();

        TypedMethod<T> method = maybeInstanceMethod.get();

        if (method.getParametersCount() != 0) {
            Logger.debug("The method " + rawMethod + " has more parameters.");
            return Optional.empty();
        }

        NoParametersMethod<T> strategy = new NoParametersMethod<>(task, method);
        return Optional.of(strategy);
    }

    @Override
    public void apply() {
        T instance = emptyMethod.getInvoker().invoke();
        getTask().complete(instance);
    }

    public static class NoParametersMethodFacade implements InstanceStrategyFacade, RunAfter<InstanceStrategyFacade> {
        public static final NoParametersMethodFacade INSTANCE = new NoParametersMethodFacade();

        private NoParametersMethodFacade() {

        }

        @Override
        public <T> Optional<? extends InstanceStrategy<T>> retrieve(InstancerTask<T> task) {
            Class<T> toInstance = task.getToInstance();
            for (var method : toInstance.getDeclaredMethods()) {
                Optional<NoParametersMethod<T>> instance = tryCreateWith(task, method);

                if (instance.isPresent())
                    return instance;

            }
            return Optional.empty();
        }

        @Override
        public Prioritized<InstanceStrategyFacade> runAfter() {
            return NoParametersConstructor.NoParametersConstructorFacade.INSTANCE;
        }
    }
}

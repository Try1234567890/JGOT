package me.tr.jgot.instancer.strategies.defaults;

import me.tr.jgot.annotations.instancer.Initialize;
import me.tr.jgot.beans.components.executable.method.GenericMethod;
import me.tr.jgot.beans.components.executable.method.TypedMethod;
import me.tr.jgot.exceptions.InstancerException;
import me.tr.jgot.instancer.InstancerTask;
import me.tr.jgot.instancer.strategies.InstanceStrategy;
import me.tr.jgot.instancer.strategies.InstanceStrategyFacade;
import me.tr.jgot.utility.priority.Prioritized;
import me.tr.jgot.utility.priority.RunAfter;

import java.util.*;

public class MethodsStrategy<T> extends InstanceStrategy<T> {
    private final List<TypedMethod<T>> candidates;

    /*package-protected to permit tot AnnotatedMethodsStrategy to access.*/
    MethodsStrategy(InstancerTask<T> task,
                    List<TypedMethod<T>> candidates) {
        super(task);
        this.candidates = candidates;
    }

    @Override
    public void apply() {
        HashSet<InstancerException> exs = new HashSet<>();

        Class<T> toInstance = getTask().getToInstance();
        for (TypedMethod<T> method : candidates) {
            try {
                Object[] args = getTask().getArguments().withValues(method.getParameters());
                T newInstance = method.getInvoker().invoke(args);
                getTask().complete(newInstance);
                return;
            } catch (Throwable t) {
                exs.add(new InstancerException("Tentative to instance " + toInstance + " with " + method.toSimpleString() + " failed.", t));
            }
        }

        throw buildEx(exs);
    }

    private InstancerException buildEx(Set<InstancerException> exs) {
        InstancerException ex = new InstancerException("All tentative to instance " + getTask().getToInstance() + " with its instance methods failed.");

        for (InstancerException ie : exs) {
            ex.addSuppressed(ie);
        }

        return ex;
    }

    public static class DefaultMethodStrategyFacade implements InstanceStrategyFacade, RunAfter<InstanceStrategyFacade> {
        public static final DefaultMethodStrategyFacade INSTANCE = new DefaultMethodStrategyFacade();

        private DefaultMethodStrategyFacade() {

        }

        @Override
        public <T> Optional<? extends InstanceStrategy<T>> retrieve(InstancerTask<T> task) {
            Class<T> toInstance = task.getToInstance();
            List<TypedMethod<T>> candidates = new ArrayList<>();

            for (var rawMethod : toInstance.getDeclaredMethods()) {
                Optional<TypedMethod<T>> maybeInstanceMethod = GenericMethod.canBeAnInstanceMethod(rawMethod, task.getToInstance());

                if (maybeInstanceMethod.isPresent()) {
                    TypedMethod<T> instanceMethod = maybeInstanceMethod.get();
                    if (instanceMethod.hasAnnotation(Initialize.class)) {
                        // Skip methods with @Initialize because are
                        // handled by another strategy.
                        continue;
                    }
                    candidates.add(instanceMethod);
                }

            }

            return candidates.isEmpty() ? Optional.empty() : Optional.of(new MethodsStrategy<>(task, candidates));
        }

        @Override
        public Prioritized<InstanceStrategyFacade> runAfter() {
            return ConstructorsStrategy.DefaultConstructorStrategyFacade.INSTANCE;
        }
    }
}

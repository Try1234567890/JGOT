package me.tr.jgot.instancer.strategies.defaults;

import me.tr.jgot.beans.components.executable.constructor.CanonicalConstructor;
import me.tr.jgot.instancer.InstancerTask;
import me.tr.jgot.instancer.strategies.InstanceStrategy;
import me.tr.jgot.instancer.strategies.InstanceStrategyFacade;
import me.tr.jgot.instancer.strategies.creator.InstanceCreatorStrategy;
import me.tr.jgot.utility.priority.Prioritized;
import me.tr.jgot.utility.priority.RunAfter;

import java.util.Optional;

public class RecordStrategy<T> extends InstanceStrategy<T> {
    private final CanonicalConstructor<T> constructor;

    private RecordStrategy(InstancerTask<T> task, Class<T> recordClass) {
        super(task);
        this.constructor = CanonicalConstructor.of(recordClass);
    }

    @Override
    public void apply() {
        Object[] args = getTask().getArguments().withValues(constructor.getParameters());
        T instance = constructor.getInvoker().invoke(args);
        getTask().complete(instance);
    }

    public static class RecordStrategyFacade implements InstanceStrategyFacade, RunAfter<InstanceStrategyFacade> {
        public static final RecordStrategyFacade INSTANCE = new RecordStrategyFacade();

        private RecordStrategyFacade() {
        }

        @Override
        public <T> Optional<? extends InstanceStrategy<T>> retrieve(InstancerTask<T> task) {
            Class<T> cls = task.getToInstance();
            return cls.isRecord() ? Optional.of(new RecordStrategy<>(task, cls)) : Optional.empty();
        }

        @Override
        public Prioritized<InstanceStrategyFacade> runAfter() {
            return InstanceCreatorStrategy.InstanceCreatorStrategyFacade.INSTANCE;
        }
    }
}

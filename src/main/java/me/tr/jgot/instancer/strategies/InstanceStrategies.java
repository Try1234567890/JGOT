package me.tr.jgot.instancer.strategies;

import me.tr.jgot.instancer.InstancerTask;
import me.tr.jgot.instancer.strategies.creator.InstanceCreatorStrategy;
import me.tr.jgot.instancer.strategies.defaults.AnnotatedMethodsStrategyFacade;
import me.tr.jgot.instancer.strategies.defaults.ConstructorsStrategy;
import me.tr.jgot.instancer.strategies.defaults.MethodsStrategy;
import me.tr.jgot.instancer.strategies.defaults.RecordStrategy;
import me.tr.jgot.instancer.strategies.noparams.NoParametersConstructor;
import me.tr.jgot.instancer.strategies.noparams.NoParametersMethod;
import me.tr.jgot.registries.CollectionRegistry;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.PriorityQueue;

public class InstanceStrategies extends CollectionRegistry<InstanceStrategyFacade> {
    private InstanceStrategies() {
        super(new PriorityQueue<>());
        register(NoParametersMethod.NoParametersMethodFacade.INSTANCE);
        register(NoParametersConstructor.NoParametersConstructorFacade.INSTANCE);
        register(RecordStrategy.RecordStrategyFacade.INSTANCE);
        register(AnnotatedMethodsStrategyFacade.INSTANCE);
        register(AnnotatedMethodsStrategyFacade.INSTANCE);
        register(MethodsStrategy.DefaultMethodStrategyFacade.INSTANCE);
        register(ConstructorsStrategy.DefaultConstructorStrategyFacade.INSTANCE);
        register(InstanceCreatorStrategy.InstanceCreatorStrategyFacade.INSTANCE);
    }

    private static class Holder {
        private static final InstanceStrategies INSTANCE = new InstanceStrategies();
    }

    public static InstanceStrategies getInstance() {
        return Holder.INSTANCE;
    }

    public static void newStrategy(InstanceStrategyFacade facade) {
        getInstance().register(facade);
    }

    public static <T> List<InstanceStrategy<T>> getStrategiesFor(InstancerTask<T> task) {
        List<InstanceStrategy<T>> strategies = new ArrayList<>();
        for (InstanceStrategyFacade facade : getInstance().internalCollection) {
            Optional<? extends InstanceStrategy<T>> maybeStrategy = facade.retrieve(task);

            if (maybeStrategy.isPresent()) {
                InstanceStrategy<T> strategy = maybeStrategy.get();
                strategies.add(strategy);
            }
        }

        return strategies;
    }
}
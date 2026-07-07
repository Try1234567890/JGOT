package me.tr.jgot.instancer.strategies.creator;

import me.tr.jgot.annotations.instancer.Creator;
import me.tr.jgot.exceptions.TypeMismatchException;
import me.tr.jgot.instancer.DeserializerTaskInstancerTask;
import me.tr.jgot.instancer.InstancerTask;
import me.tr.jgot.instancer.strategies.InstanceStrategy;
import me.tr.jgot.instancer.strategies.InstanceStrategyFacade;
import me.tr.jgot.options.MapOption;
import me.tr.jgot.utility.priority.RunAsFirst;

import java.util.Optional;

@SuppressWarnings("unchecked")
public class InstanceCreatorStrategy<T> extends InstanceStrategy<T> {
    private final InstanceCreator<T> creator;

    private InstanceCreatorStrategy(InstancerTask<T> task,
                                    InstanceCreator<T> creator) {
        super(task);
        this.creator = creator;
    }

    private static <T> Optional<InstanceCreatorStrategy<T>> of(InstancerTask<T> task) {
        Class<T> toInstance = task.getToInstance();

        if (toInstance.isAnnotationPresent(Creator.class)) {
            Creator creatorAnn = toInstance.getAnnotation(Creator.class);
            InstanceCreator<?> creator = InstanceCreatorProvider.getCreator(creatorAnn.value());

            return Optional.of(new InstanceCreatorStrategy<>(task, ensureType(creator, toInstance)));
        }

        if (task instanceof DeserializerTaskInstancerTask<T> instancerTask)
            return of(instancerTask);

        return Optional.empty();
    }

    private static <T> Optional<InstanceCreatorStrategy<T>> of(DeserializerTaskInstancerTask<T> task) {
        MapOption<Class<?>, InstanceCreator<?>> creators = task.getTask().getTranslatorOptions().INSTANCE_CREATORS;
        Class<T> toInstance = task.getToInstance();

        if (!creators.containsKey(toInstance)) return Optional.empty();

        InstanceCreator<?> creator = creators.get(toInstance);
        return Optional.of(new InstanceCreatorStrategy<>(task, ensureType(creator, toInstance)));
    }

    private static <T> InstanceCreator<T> ensureType(InstanceCreator<?> creator, Class<T> toInstance) {
        if (!creator.getType().isAssignableFrom(toInstance)) {
            throw new TypeMismatchException("The creator found for " + toInstance.getName() + " isn't a creator for it. " +
                    "The class to instance is " + toInstance.getTypeName() + " and the creator instances " + creator.getType().getTypeName() + " types.");
        }

        return (InstanceCreator<T>) creator;
    }

    @Override
    public void apply() {
        T instance = creator.create(getTask().getRawArguments());
        getTask().complete(instance);
    }


    public static class InstanceCreatorStrategyFacade implements InstanceStrategyFacade, RunAsFirst<InstanceStrategyFacade> {
        public static final InstanceCreatorStrategyFacade INSTANCE = new InstanceCreatorStrategyFacade();

        @Override
        public <T> Optional<? extends InstanceStrategy<T>> retrieve(InstancerTask<T> task) {
            return InstanceCreatorStrategy.of(task);
        }

    }
}

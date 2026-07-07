package me.tr.jgot.instancer.strategies.creator.containers.collections;

import me.tr.jgot.beans.components.executable.parameters.ArgumentsContainer;
import me.tr.jgot.instancer.strategies.creator.containers.ContainerInstanceCreator;

import java.util.HashSet;
import java.util.Set;

public class SetInstanceCreator implements ContainerInstanceCreator<Set<?>> {
    public static final SetInstanceCreator INSTANCE = new SetInstanceCreator();


    @Override
    public Set<?> create(ArgumentsContainer arguments) {
        int initialSize = arguments.getAsOrDefault(INITIAL_CAPACITY_KEY, int.class, 1);
        return new HashSet<>(initialSize);
    }
}
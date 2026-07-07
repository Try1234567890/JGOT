package me.tr.jgot.instancer.strategies.creator.containers.collections;

import me.tr.jgot.beans.components.executable.parameters.ArgumentsContainer;
import me.tr.jgot.instancer.strategies.creator.containers.ContainerInstanceCreator;

import java.util.ArrayDeque;
import java.util.Deque;

public class DequeInstanceCreator implements ContainerInstanceCreator<Deque<?>> {
    public static final DequeInstanceCreator INSTANCE = new DequeInstanceCreator();

    @Override
    public Deque<?> create(ArgumentsContainer arguments) {
        int initialSize = arguments.getAsOrDefault(INITIAL_CAPACITY_KEY, int.class, 1);
        return new ArrayDeque<>(initialSize);
    }
}

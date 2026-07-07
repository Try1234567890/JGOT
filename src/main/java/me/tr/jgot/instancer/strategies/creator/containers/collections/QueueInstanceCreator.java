package me.tr.jgot.instancer.strategies.creator.containers.collections;

import me.tr.jgot.beans.components.executable.parameters.ArgumentsContainer;
import me.tr.jgot.instancer.strategies.creator.containers.ContainerInstanceCreator;

import java.util.PriorityQueue;
import java.util.Queue;

public class QueueInstanceCreator implements ContainerInstanceCreator<Queue<?>> {
    public static final QueueInstanceCreator INSTANCE = new QueueInstanceCreator();

    @Override
    public Queue<?> create(ArgumentsContainer arguments) {
        int initialSize = arguments.getAsOrDefault(INITIAL_CAPACITY_KEY, int.class, 1);
        return new PriorityQueue<>(initialSize);
    }
}

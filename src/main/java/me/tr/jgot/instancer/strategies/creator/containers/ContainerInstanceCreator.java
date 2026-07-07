package me.tr.jgot.instancer.strategies.creator.containers;

import me.tr.jgot.instancer.strategies.creator.InstanceCreator;

public interface ContainerInstanceCreator<T> extends InstanceCreator<T> {
    String INITIAL_CAPACITY_KEY = "initialCapacity";
}

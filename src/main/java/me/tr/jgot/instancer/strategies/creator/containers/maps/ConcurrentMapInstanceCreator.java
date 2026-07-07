package me.tr.jgot.instancer.strategies.creator.containers.maps;

import me.tr.jgot.beans.components.executable.parameters.ArgumentsContainer;
import me.tr.jgot.instancer.strategies.creator.containers.ContainerInstanceCreator;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class ConcurrentMapInstanceCreator implements ContainerInstanceCreator<ConcurrentMap<?, ?>> {
    public static final ConcurrentMapInstanceCreator INSTANCE = new ConcurrentMapInstanceCreator();


    @Override
    public ConcurrentMap<?, ?> create(ArgumentsContainer arguments) {
        int initialSize = arguments.getAsOrDefault(INITIAL_CAPACITY_KEY, int.class, 1);
        return new ConcurrentHashMap<>(initialSize);
    }
}

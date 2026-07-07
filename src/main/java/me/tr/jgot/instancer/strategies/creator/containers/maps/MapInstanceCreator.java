package me.tr.jgot.instancer.strategies.creator.containers.maps;

import me.tr.jgot.beans.components.executable.parameters.ArgumentsContainer;
import me.tr.jgot.instancer.strategies.creator.containers.ContainerInstanceCreator;

import java.util.HashMap;
import java.util.Map;

public class MapInstanceCreator implements ContainerInstanceCreator<Map<?, ?>> {
    public static final MapInstanceCreator INSTANCE = new MapInstanceCreator();


    @Override
    public Map<?, ?> create(ArgumentsContainer arguments) {
        int initialSize = arguments.getAsOrDefault(INITIAL_CAPACITY_KEY, int.class, 1);
        return new HashMap<>(initialSize);
    }
}

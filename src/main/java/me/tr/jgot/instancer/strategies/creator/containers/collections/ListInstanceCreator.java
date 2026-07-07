package me.tr.jgot.instancer.strategies.creator.containers.collections;

import me.tr.jgot.beans.components.executable.parameters.ArgumentsContainer;
import me.tr.jgot.instancer.strategies.creator.containers.ContainerInstanceCreator;

import java.util.ArrayList;
import java.util.List;

public class ListInstanceCreator implements ContainerInstanceCreator<List<?>> {
    public static final ListInstanceCreator INSTANCE = new ListInstanceCreator();


    @Override
    public List<?> create(ArgumentsContainer arguments) {
        int initialSize = arguments.getAsOrDefault(INITIAL_CAPACITY_KEY, int.class, 1);
        return new ArrayList<>(initialSize);
    }
}
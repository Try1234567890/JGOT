package me.tr.jgot.instancer.strategies.creator.containers.arrays;

import me.tr.jgot.beans.components.executable.parameters.ArgumentsContainer;
import me.tr.jgot.instancer.strategies.creator.InstanceCreator;
import me.tr.jgot.instancer.strategies.creator.containers.maps.MapInstanceCreator;

import java.lang.reflect.Array;

public class IntArrayInstanceCreator implements InstanceCreator<int[]> {
    public static final IntArrayInstanceCreator INSTANCE = new IntArrayInstanceCreator();


    @Override
    public int[] create(ArgumentsContainer arguments) {
        int initialSize = arguments.getAsOrDefault(MapInstanceCreator.INITIAL_CAPACITY_KEY, int.class, 0);
        return (int[]) Array.newInstance(int.class, initialSize);
    }
}
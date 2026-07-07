package me.tr.jgot.instancer.strategies.creator.containers.arrays;

import me.tr.jgot.beans.components.executable.parameters.ArgumentsContainer;
import me.tr.jgot.instancer.strategies.creator.InstanceCreator;
import me.tr.jgot.instancer.strategies.creator.containers.maps.MapInstanceCreator;

import java.lang.reflect.Array;

public class LongArrayInstanceCreator implements InstanceCreator<long[]> {
    public static final LongArrayInstanceCreator INSTANCE = new LongArrayInstanceCreator();


    @Override
    public long[] create(ArgumentsContainer arguments) {
        int initialSize = arguments.getAsOrDefault(MapInstanceCreator.INITIAL_CAPACITY_KEY, int.class, 0);
        return (long[]) Array.newInstance(long.class, initialSize);
    }
}
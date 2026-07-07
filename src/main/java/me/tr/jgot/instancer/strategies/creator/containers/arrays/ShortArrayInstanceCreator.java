package me.tr.jgot.instancer.strategies.creator.containers.arrays;

import me.tr.jgot.beans.components.executable.parameters.ArgumentsContainer;
import me.tr.jgot.instancer.strategies.creator.InstanceCreator;
import me.tr.jgot.instancer.strategies.creator.containers.maps.MapInstanceCreator;

import java.lang.reflect.Array;

public class ShortArrayInstanceCreator implements InstanceCreator<short[]> {
    public static final ShortArrayInstanceCreator INSTANCE = new ShortArrayInstanceCreator();


    @Override
    public short[] create(ArgumentsContainer arguments) {
        int initialSize = arguments.getAsOrDefault(MapInstanceCreator.INITIAL_CAPACITY_KEY, int.class, 0);
        return (short[]) Array.newInstance(short.class, initialSize);
    }
}
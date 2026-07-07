package me.tr.jgot.instancer.strategies.creator.containers.arrays;

import me.tr.jgot.beans.components.executable.parameters.ArgumentsContainer;
import me.tr.jgot.instancer.strategies.creator.InstanceCreator;
import me.tr.jgot.instancer.strategies.creator.containers.maps.MapInstanceCreator;

import java.lang.reflect.Array;

public class BooleanArrayInstanceCreator implements InstanceCreator<boolean[]> {
    public static final BooleanArrayInstanceCreator INSTANCE = new BooleanArrayInstanceCreator();


    @Override
    public boolean[] create(ArgumentsContainer arguments) {
        int initialSize = arguments.getAsOrDefault(MapInstanceCreator.INITIAL_CAPACITY_KEY, int.class, 0);
        return (boolean[]) Array.newInstance(boolean.class, initialSize);
    }
}
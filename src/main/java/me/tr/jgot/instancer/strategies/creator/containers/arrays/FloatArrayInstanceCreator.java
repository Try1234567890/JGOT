package me.tr.jgot.instancer.strategies.creator.containers.arrays;

import me.tr.jgot.beans.components.executable.parameters.ArgumentsContainer;
import me.tr.jgot.instancer.strategies.creator.InstanceCreator;
import me.tr.jgot.instancer.strategies.creator.containers.maps.MapInstanceCreator;

import java.lang.reflect.Array;

public class FloatArrayInstanceCreator implements InstanceCreator<float[]> {
    public static final FloatArrayInstanceCreator INSTANCE = new FloatArrayInstanceCreator();


    @Override
    public float[] create(ArgumentsContainer arguments) {
        int initialSize = arguments.getAsOrDefault(MapInstanceCreator.INITIAL_CAPACITY_KEY, int.class, 0);
        return (float[]) Array.newInstance(float.class, initialSize);
    }
}
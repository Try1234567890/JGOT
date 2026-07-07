package me.tr.jgot.instancer.strategies.creator.containers.arrays;

import me.tr.jgot.beans.components.executable.parameters.ArgumentsContainer;
import me.tr.jgot.instancer.strategies.creator.InstanceCreator;
import me.tr.jgot.instancer.strategies.creator.containers.maps.MapInstanceCreator;

import java.lang.reflect.Array;

public class DoubleArrayInstanceCreator implements InstanceCreator<double[]> {
    public static final DoubleArrayInstanceCreator INSTANCE = new DoubleArrayInstanceCreator();


    @Override
    public double[] create(ArgumentsContainer arguments) {
        int initialSize = arguments.getAsOrDefault(MapInstanceCreator.INITIAL_CAPACITY_KEY, int.class, 0);
        return (double[]) Array.newInstance(double.class, initialSize);
    }
}
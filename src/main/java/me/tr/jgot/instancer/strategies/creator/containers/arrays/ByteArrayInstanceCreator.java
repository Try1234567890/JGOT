package me.tr.jgot.instancer.strategies.creator.containers.arrays;

import me.tr.jgot.beans.components.executable.parameters.ArgumentsContainer;
import me.tr.jgot.instancer.strategies.creator.InstanceCreator;
import me.tr.jgot.instancer.strategies.creator.containers.maps.MapInstanceCreator;

import java.lang.reflect.Array;

public class ByteArrayInstanceCreator implements InstanceCreator<byte[]> {
    public static final ByteArrayInstanceCreator INSTANCE = new ByteArrayInstanceCreator();


    @Override
    public byte[] create(ArgumentsContainer arguments) {
        int initialSize = arguments.getAsOrDefault(MapInstanceCreator.INITIAL_CAPACITY_KEY, int.class, 0);
        return (byte[]) Array.newInstance(byte.class, initialSize);
    }
}
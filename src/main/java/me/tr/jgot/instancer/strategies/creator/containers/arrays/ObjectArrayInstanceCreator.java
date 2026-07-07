package me.tr.jgot.instancer.strategies.creator.containers.arrays;

import me.tr.jgot.beans.components.executable.parameters.ArgumentsContainer;
import me.tr.jgot.instancer.strategies.creator.InstanceCreator;
import me.tr.jgot.instancer.strategies.creator.containers.maps.MapInstanceCreator;

import java.lang.reflect.Array;

public class ObjectArrayInstanceCreator implements InstanceCreator<Object[]> {
    public static final String COMPONENT_TYPE_KEY = "componentType";

    public static final ObjectArrayInstanceCreator INSTANCE = new ObjectArrayInstanceCreator();


    @Override
    public Object[] create(ArgumentsContainer arguments) {
        int initialSize = arguments.getAsOrDefault(MapInstanceCreator.INITIAL_CAPACITY_KEY, int.class, 0);
        Class<?> compType = arguments.getAs(COMPONENT_TYPE_KEY, Class.class).orElseGet(() -> getComponentType(arguments));
        return (Object[]) Array.newInstance(compType, initialSize);
    }

    private Class<?> getComponentType(ArgumentsContainer arguments) {
        if (arguments.size() == 1) {
            Object value = arguments.values().iterator().next();
            if (value instanceof Class<?> cls) return cls;
        }
        return Object.class;
    }
}
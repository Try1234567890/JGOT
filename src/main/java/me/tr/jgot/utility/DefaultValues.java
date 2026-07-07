package me.tr.jgot.utility;

import me.tr.jgot.registries.Registry;

import java.util.*;

/**
 * This class is a utility class that contains all defaults value for classes.
 * <p>
 * This class is mainly used for primitive types because providing a null-value
 * to a component of primitive type can cause errors.
 */
public class DefaultValues extends Registry<Class<?>, Object> {

    private DefaultValues() {
        // Primitives & Wrappers
        register(int.class, -1);
        register(Integer.class, -1);
        register(byte.class, (byte) -1);
        register(Byte.class, (byte) -1);
        register(short.class, (short) -1);
        register(Short.class, (short) -1);
        register(long.class, -1L);
        register(Long.class, -1L);
        register(float.class, -1.0f);
        register(Float.class, -1.0f);
        register(double.class, -1.0d);
        register(Double.class, -1.0d);
        register(char.class, '\000');
        register(Character.class, '\000');
        register(boolean.class, false);
        register(Boolean.class, false);
        register(String.class, "");

        // Collections
        register(List.class, new ArrayList<>());
        register(Set.class, new HashSet<>());
        register(Collection.class, new ArrayList<>());
        register(Map.class, new HashMap<>());

        // Arrays
        register(Object[].class, new Object[0]);
        register(int[].class, new int[0]);
        register(byte[].class, new byte[0]);
        register(short[].class, new short[0]);
        register(long[].class, new long[0]);
        register(float[].class, new float[0]);
        register(double[].class, new double[0]);
        register(char[].class, new char[0]);
        register(boolean[].class, new boolean[0]);
    }

    public static DefaultValues getInstance() {
        return SingletonHolder.INSTANCE;
    }

    /**
     * Retrieve the default value for {@code class}.
     *
     * @param cls The class to retrieve def-value for.
     * @return The default value if found, otherwise {@code null}.
     */
    public static Object getDefaultValue(Class<?> cls) {
        return getInstance().get(cls);
    }

    private static class SingletonHolder {
        private static final DefaultValues INSTANCE = new DefaultValues();
    }
}

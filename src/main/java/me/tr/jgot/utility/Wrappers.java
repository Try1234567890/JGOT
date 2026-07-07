package me.tr.jgot.utility;

import me.tr.utilities.validators.Preconditions;

import java.util.Map;

/**
 * This is a utility class useful to retrieve wrappers
 * of primitives data type and vice versa.
 */
public abstract class Wrappers {
    private Wrappers() throws InstantiationException {
        throw new InstantiationException("Cannot instantiate utility classes.");
    }

    private static final Map<Class<?>, Class<?>> WRAPPERS_PRIMITIVE = Map.of(
            Byte.class, byte.class,
            Character.class, char.class,
            Integer.class, int.class,
            Double.class, double.class,
            Float.class, float.class,
            Long.class, long.class,
            Short.class, short.class,
            Boolean.class, boolean.class
    );
    private static final Map<Class<?>, Class<?>> PRIMITIVE_WRAPPERS = Map.of(
            byte.class, Byte.class,
            char.class, Character.class,
            int.class, Integer.class,
            double.class, Double.class,
            float.class, Float.class,
            long.class, Long.class,
            short.class, Short.class,
            boolean.class, Boolean.class
    );

    /**
     * Checks if the {@code class} is a primitive or a wrapper.
     * <p>
     * {@link String} is considered a primitive class.
     *
     * @param cls The class to check.
     * @return {@code true} if it is, otherwise {@code false}.
     */
    public static boolean isPrimitiveOrWrapper(Class<?> cls) {
        // Implicit nulls-check
        return isPrimitive(cls) || isWrapper(cls);
    }

    /**
     * Checks if the {@code class} is a wrapper.
     * <p>
     * {@link String} is not considered a wrapper class.
     *
     * @param cls The class to check.
     * @return {@code true} if it is, otherwise {@code false}.
     */
    public static boolean isWrapper(Class<?> cls) {
        Preconditions.parameterNotNull(cls, "cls");
        return WRAPPERS_PRIMITIVE.containsKey(cls);
    }

    /**
     * Checks if the {@code class} is a primitive type.
     * <p>
     * {@link String} is considered a primitive class.
     *
     * @param cls The class to check.
     * @return {@code true} if it is, otherwise {@code false}.
     */
    public static boolean isPrimitive(Class<?> cls) {
        Preconditions.parameterNotNull(cls, "cls");

        return cls.isPrimitive() ||
                // Consider all CharSequence objects as a primitive type!
                CharSequence.class.isAssignableFrom(cls);
    }

    /**
     * Retrieve the wrapper of the provided primitive class.
     * <p>
     * If the {@code class} is not a {@code primitive}, the {@code class} will be returned.
     *
     * @param cls The primitive class.
     * @return The wrapper class if found, otherwise the provided class.
     */
    public static Class<?> getWrapper(Class<?> cls) {
        Preconditions.parameterNotNull(cls, "cls");

        if (!cls.isPrimitive()) {
            Logger.debug(cls.getTypeName() + " is not a primitive. Cannot retrieve wrapper.");
            return cls;
        }
        return PRIMITIVE_WRAPPERS.get(cls);
    }

    /**
     * Retrieve the primitive of the provided wrapper class.
     * <p>
     * If the {@code class} is not a {@code wrapper}, the {@code class} will be returned.
     *
     * @param cls The wrapper class.
     * @return The primitive class if found, otherwise the provided class.
     */
    public static Class<?> getPrimitive(Class<?> cls) {
        Preconditions.parameterNotNull(cls, "cls");

        if (!isWrapper(cls)) {
            Logger.debug(cls.getTypeName() + " is not a wrapper. Cannot retrieve primitive.");
            return cls;
        }
        return WRAPPERS_PRIMITIVE.get(cls);
    }
}
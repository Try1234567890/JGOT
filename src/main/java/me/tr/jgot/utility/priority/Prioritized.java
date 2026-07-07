package me.tr.jgot.utility.priority;

import org.jetbrains.annotations.NotNull;

import java.util.Comparator;

/**
 * A {@code Prioritized} object represents a generic element or process that has a
 * priority, represented by an integer, relative to other similar objects.
 * <p>
 * This is useful for determining execution/selection order, filtering, limiting processes, etc.
 * </p>
 * * <p>
 * By default, the natural ordering ({@link #compareTo}) is configured in <b>descending</b> order
 * (higher priority value comes first).
 * </p>
 */
@SuppressWarnings("unchecked")
public interface Prioritized<T extends Prioritized<T>> extends Comparable<T> {

    /**
     * Retrieves the priority of this process.
     *
     * @return the priority of this process.
     */
    int priority();

    /**
     * Compares this object with another for order using ascending priority
     * (lower priority values come first).
     *
     * @param o the object to be compared.
     * @return a negative integer, zero, or a positive integer as this object
     * is less than, equal to, or greater than the specified object.
     */
    default int ascending(@NotNull T o) {
        return Comparator.comparingInt(T::priority)
                .compare((T) this, o);
    }

    /**
     * Compares this object with another for order using descending priority
     * (higher priority values come first).
     *
     * @param o the object to be compared.
     * @return a negative integer, zero, or a positive integer as this object
     * is greater than, equal to, or less than the specified object.
     */
    default int descending(@NotNull T o) {
        return Comparator.comparingInt(T::priority)
                .reversed()
                .compare((T) this, o);
    }

    @Override
    default int compareTo(@NotNull T o) {
        return descending(o);
    }

    static Comparator<Prioritized<?>> comparatorAscending() {
        return Comparator.comparingInt(Prioritized::priority);
    }

    static Comparator<Prioritized<?>> comparatorDescending() {
        return comparatorAscending().reversed();
    }
}
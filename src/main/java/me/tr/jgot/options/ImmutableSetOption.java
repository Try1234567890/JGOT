package me.tr.jgot.options;

import me.tr.jgot.utility.Logger;

import java.util.Collection;
import java.util.Set;
import java.util.function.Predicate;

/**
 * Represent an option that contains a {@link Set}.
 * <p>This implements {@link Set} so can be provided as a {@link Set} too.
 * <p>
 * This implementation is immutable, so any remove, add or retain operation
 * will be ignored.
 */
public class ImmutableSetOption<V> extends SetOption<V> {
    @Override
    public boolean add(V v) {
        Logger.LOGGER.warn("Cannot modify immutable set.");
        return false;
    }

    @Override
    public boolean remove(Object o) {
        Logger.LOGGER.warn("Cannot modify immutable set.");
        return false;
    }

    @Override
    public boolean addAll(Collection<? extends V> c) {
        Logger.LOGGER.warn("Cannot modify immutable set.");
        return false;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        Logger.LOGGER.warn("Cannot modify immutable set.");
        return false;
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        Logger.LOGGER.warn("Cannot modify immutable set.");
        return false;
    }

    @Override
    public boolean removeIf(Predicate<? super V> filter) {
        Logger.LOGGER.warn("Cannot modify immutable set.");
        return false;
    }

    @Override
    public void clear() {
        Logger.LOGGER.warn("Cannot modify immutable set.");

    }
}

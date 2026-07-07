package me.tr.jgot.options;

import me.tr.jgot.utility.Logger;

import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;

/**
 * Represent an option that contains a {@link List}.
 * <p>This implements {@link List} so can be provided as a {@link List} too.
 * <p>
 * This implementation is immutable, so any remove, add or retain operation
 * will be ignored.
 */
public class ImmutableListOption<V> extends ListOption<V> {

    @Override
    public boolean add(V v) {
        Logger.LOGGER.warn("Cannot modify immutable list.");
        return true;
    }

    @Override
    public void add(int index, V element) {
        Logger.LOGGER.warn("Cannot modify immutable list.");
    }

    @Override
    public boolean addAll(Collection<? extends V> c) {
        Logger.LOGGER.warn("Cannot modify immutable list.");
        return false;
    }

    @Override
    public boolean addAll(int index, Collection<? extends V> c) {
        Logger.LOGGER.warn("Cannot modify immutable list.");
        return false;
    }

    @Override
    public void addFirst(V v) {
        Logger.LOGGER.warn("Cannot modify immutable list.");

    }

    @Override
    public void addLast(V v) {
        Logger.LOGGER.warn("Cannot modify immutable list.");

    }

    @Override
    public boolean remove(Object o) {
        Logger.LOGGER.warn("Cannot modify immutable list.");
        return false;
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        Logger.LOGGER.warn("Cannot modify immutable list.");
        return false;
    }

    @Override
    public V remove(int index) {
        Logger.LOGGER.warn("Cannot modify immutable list.");
        return null;
    }

    @Override
    public boolean removeIf(Predicate<? super V> filter) {
        Logger.LOGGER.warn("Cannot modify immutable list.");
        return false;
    }

    @Override
    public V removeFirst() {
        Logger.LOGGER.warn("Cannot modify immutable list.");
        return null;
    }

    @Override
    public V removeLast() {
        Logger.LOGGER.warn("Cannot modify immutable list.");
        return null;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        Logger.LOGGER.warn("Cannot modify immutable list.");
        return false;
    }

    @Override
    public void clear() {
        Logger.LOGGER.warn("Cannot modify immutable list.");
    }
}

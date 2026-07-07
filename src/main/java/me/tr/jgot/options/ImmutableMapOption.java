package me.tr.jgot.options;

import me.tr.jgot.utility.Logger;

import java.util.Map;

/**
 * Represent an option that contains a {@link Map}.
 * <p>This implements {@link Map} so can be provided as a {@link Map} too.
 * <p>
 * This implementation is immutable, so any remove, add or retain operation
 * will be ignored.
 */
public class ImmutableMapOption<K, V> extends MapOption<K, V> {
    @Override
    public V put(K key, V value) {
        Logger.LOGGER.warn("Cannot modify immutable map.");
        return value;
    }

    @Override
    public V remove(Object key) {
        Logger.LOGGER.warn("Cannot modify immutable map.");
        return null;
    }

    @Override
    public void putAll(Map<? extends K, ? extends V> m) {
        Logger.LOGGER.warn("Cannot modify immutable map.");
    }

    @Override
    public V putIfAbsent(K key, V value) {
        Logger.LOGGER.warn("Cannot modify immutable map.");
        return value;
    }

    @Override
    public boolean remove(Object key, Object value) {
        Logger.LOGGER.warn("Cannot modify immutable map.");
        return false;
    }

    @Override
    public void clear() {
        Logger.LOGGER.warn("Cannot modify immutable map.");

    }
}

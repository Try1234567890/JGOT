package me.tr.jgot.utility.priority;

public interface RunAsFirst<T extends Prioritized<T>> extends Prioritized<T> {

    /**
     * {@inheritDoc}
     *
     * @return The {@link Integer#MAX_VALUE}.
     */

    @Override
    default int priority() {
        return Integer.MAX_VALUE;
    }
}

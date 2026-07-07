package me.tr.jgot.utility.priority;

public interface RunAsLast<T extends Prioritized<T>> extends Prioritized<T> {

    /**
     * {@inheritDoc}
     *
     * @return The {@link Integer#MIN_VALUE}.
     */
    @Override
    default int priority() {
        return Integer.MIN_VALUE;
    }
}

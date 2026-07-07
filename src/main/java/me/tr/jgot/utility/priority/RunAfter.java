package me.tr.jgot.utility.priority;


public interface RunAfter<T extends Prioritized<T>> extends Prioritized<T> {

    /**
     * Retrieve the previous process before this.
     *
     * @return the previous process before this
     */
    Prioritized<T> runAfter();

    /**
     * {@inheritDoc}
     *
     * @return The {@link Prioritized#priority()} of {@link #runAfter()} {@code minus 1}.
     */
    @Override
    default int priority() {
        return runAfter().priority() - 1;
    }
}

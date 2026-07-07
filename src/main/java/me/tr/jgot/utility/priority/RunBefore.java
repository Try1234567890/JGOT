package me.tr.jgot.utility.priority;

public interface RunBefore<T extends Prioritized<T>> extends Prioritized<T> {

    /**
     * Retrieve the next process after this.
     *
     * @return the next process after this
     */
    Prioritized<T> runBefore();

    /**
     * {@inheritDoc}
     *
     * @return The {@link Prioritized#priority()} of {@link #runBefore()} {@code plus 1}.
     */
    @Override
    default int priority() {
        return runBefore().priority() + 1;
    }
}

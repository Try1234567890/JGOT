package me.tr.jgot.beans.results;

import java.util.function.Consumer;

/**
 * The Result class is the responsabile of accepting the results
 * of any translator task. <p>
 * To can be provided a {@link Consumer} that is accepted with the
 * result when {@link #accept(T)} is called.<p>
 * Anyway, when an object is accepted a reference of it is internally
 * stored and can be accessed via {@link #getReference()}.<p>
 * This implementation is immutable, so once a result is set, it cannot be changed.
 */
public interface ImmutableResult<T> extends Result<T> {

    void acceptNewResult(T newResult);

    @Override
    default void accept(T newResult) {
        if (hasResult()) {
            throw new IllegalStateException("Result has already been set!");
        }
        acceptNewResult(newResult);
    }

    @Override
    default ImmutableResult<T> toImmutable() {
        return this;
    }
}

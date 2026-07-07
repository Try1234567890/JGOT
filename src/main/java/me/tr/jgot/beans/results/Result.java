package me.tr.jgot.beans.results;

import java.util.function.Consumer;

/**
 * The Result class is the responsabile of accepting the results
 * of any translator task. <p>
 * To can be provided a {@link Consumer} that is accepted with the
 * result when {@link #accept(T)} is called.<p>
 * Anyway, when an object is accepted a reference of it is internally
 * stored and can be accessed via {@link #getReference()}.
 *
 * @param <T> The type of the result.
 */
public interface Result<T> {

    /**
     * Accept a new result.
     *
     * @param newResult the new result
     */
    void accept(T newResult);

    /**
     * The consumer to accept with the result.
     *
     * @return the consumer to accept with the result.
     */
    Consumer<T> getConsumer();

    /**
     * The last accepted object reference.
     * If not object has been accepted, returns {@code null}.
     *
     * @return the last accepted object, or {@code null} if no object has been accepted.
     */
    T getReference();

    /**
     * Checks if the result has been set.
     *
     * @return {@code true} if the result has been set, otherwise {@code false}.
     */
    boolean hasResult();

    ImmutableResult<T> toImmutable();

    default boolean isImmutable() {
        return this instanceof ImmutableResult<T>;
    }
}

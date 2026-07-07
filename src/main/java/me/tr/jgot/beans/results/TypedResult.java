package me.tr.jgot.beans.results;

import me.tr.utilities.validators.Preconditions;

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
public class TypedResult<T> implements Result<T> {
    private final Consumer<T> consumer;
    private T reference;
    private boolean hasResult = false;

    public TypedResult(T reference,
                       Consumer<T> consumer) {
        this.reference = reference;
        this.consumer = Preconditions.simpleNotNull(consumer, (Consumer<T>) a -> {
        });
    }

    public TypedResult(Consumer<T> consumer) {
        this(null, consumer);
    }

    public TypedResult() {
        this(o -> {
        });
    }

    /**
     * Accept a new result.
     *
     * @param newResult The new result.
     */
    public void accept(T newResult) {
        hasResult = true;

        setReference(newResult);
        getConsumer().accept(newResult);
    }

    /**
     * Retrieve the consumer to accept with the result.
     * <p>
     *
     * @return the consumer to accept with the result.
     */
    public Consumer<T> getConsumer() {
        return consumer;
    }

    /**
     * Retrieve the last accepted object reference.
     * If not object has been accepted, returns {@code null}.
     *
     * @return the last accepted object, or {@code null} if no object has been accepted.
     */
    public T getReference() {
        return reference;
    }

    /**
     * Set the reference of the provided result.
     *
     * @param ref The new result.
     */
    protected void setReference(T ref) {
        this.reference = ref;
    }

    @Override
    public boolean hasResult() {
        return hasResult;
    }

    @Override
    public ImmutableResult<T> toImmutable() {
        return new ImmutableTypedResult<>(getReference(), getConsumer());
    }

    @Override
    public String toString() {
        return "Result[Reference: " + (hasResult() ? reference : "No accepted yet.") + ']';
    }
}

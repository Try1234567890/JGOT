package me.tr.jgot.beans.results;

import java.util.function.Consumer;

/**
 * The Result class is the responsabile of accepting the results
 * of any translator task. <p>
 * To can be provided a {@link Consumer} that is accepted with the
 * result when {@link #accept(Object)} is called.<p>
 * Anyway, when an object is accepted a reference of it is internally
 * stored and can be accessed via {@link #getReference()}.<p>
 * This implementation is immutable, so once a result is set, it cannot be changed.
 */
public class ObjectImmutableResult extends ObjectResult implements ImmutableResult<Object> {

    public ObjectImmutableResult(Object reference, Consumer<Object> consumer) {
        super(reference, consumer);
    }

    public ObjectImmutableResult(Consumer<Object> consumer) {
        super(consumer);
    }

    public ObjectImmutableResult() {
    }

    @Override
    public void acceptNewResult(Object newResult) {
        super.accept(newResult);
    }

    @Override
    public final void accept(Object newResult) throws IllegalStateException {
        if (hasResult()) {
            throw new IllegalStateException("Result has already been set!");
        }
        acceptNewResult(newResult);
    }
}

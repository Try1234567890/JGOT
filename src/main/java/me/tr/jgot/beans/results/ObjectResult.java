package me.tr.jgot.beans.results;

import java.util.function.Consumer;

/**
 * The Result class is the responsabile of accepting the results
 * of any translator task. <p>
 * To can be provided a {@link Consumer} that is accepted with the
 * result when {@link #accept(Object)} is called.<p>
 * Anyway, when an object is accepted a reference of it is internally
 * stored and can be accessed via {@link #getReference()}.
 */
public class ObjectResult extends TypedResult<Object> {

    public ObjectResult(Object reference, Consumer<Object> consumer) {
        super(reference, consumer);
    }

    public ObjectResult(Consumer<Object> consumer) {
        super(consumer);
    }

    public ObjectResult() {
    }
}

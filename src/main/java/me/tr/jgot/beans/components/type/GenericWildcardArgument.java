package me.tr.jgot.beans.components.type;

import java.lang.reflect.Type;

public class GenericWildcardArgument<T> extends GenericTypeArgument<T> {
    private final boolean upper;

    protected GenericWildcardArgument(Type type, GenericTypeArgument<?>[] args, boolean upper) {
        super(type, args);
        this.upper = upper;
    }

    public boolean isUpper() {
        return upper;
    }

    public boolean isLower() {
        return !upper;
    }
}

package me.tr.jgot.beans.components.type;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;

public class GenericTypeArgument<T> extends GenericType<T> {

    protected GenericTypeArgument(Type type, GenericTypeArgument<?>[] args) {
        super(type, args);
    }

    @Override
    public String toString() {
        List<String> args = Arrays.stream(getArgs()).map(GenericType::toString).toList();
        return getClass().getSimpleName() + "[" +
                "Type: " + getGenericType() +
                ", Class: " + getTypeClass() +
                ", Args (Generics): " + (args.isEmpty() ? "[NONE]" : "{" + String.join(", ", args) + "}") +
                "]";
    }

    @Override
    public String toSimpleString() {
        return getClass().getSimpleName() + " of " + getGenericType().getTypeName();
    }
}

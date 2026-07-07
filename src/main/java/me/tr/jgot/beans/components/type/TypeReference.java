package me.tr.jgot.beans.components.type;

import me.tr.utilities.validators.Preconditions;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public abstract class TypeReference<T> implements Comparable<TypeReference<T>> {
    protected final GenericType<T> type;

    protected TypeReference() {
        Type superClass = getClass().getGenericSuperclass();

        Preconditions.check(superClass instanceof ParameterizedType, // Sanity check
                "Internal error: TypeReference constructed without actual type information");

        Type type = ((ParameterizedType) superClass).getActualTypeArguments()[0];
        this.type = GenericType.of(type);
    }

    public GenericType<T> getType() {
        return type;
    }

    @Override
    public int compareTo(@NotNull TypeReference<T> o) {
        return 0;
    }
}

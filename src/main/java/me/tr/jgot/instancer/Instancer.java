package me.tr.jgot.instancer;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.components.type.TypeReference;
import me.tr.jgot.exceptions.InstancerException;

import java.util.HashMap;
import java.util.Map;

public interface Instancer<T> {

    T newInstance(Class<T> cls, Map<String, Object> rawArguments) throws InstancerException;

    default T newInstance(GenericType<T> type, Map<String, Object> rawArguments) throws InstancerException {
        return newInstance(type.getTypeClass(), rawArguments);
    }

    default T newInstance(TypeReference<T> reference, Map<String, Object> rawArguments) throws InstancerException {
        return newInstance(reference.getType(), rawArguments);
    }

    default T newInstance(Class<T> cls) throws InstancerException {
        return newInstance(cls, new HashMap<>());
    }

    default T newInstance(GenericType<T> type) throws InstancerException {
        return newInstance(type.getTypeClass());
    }

    default T newInstance(TypeReference<T> reference) throws InstancerException {
        return newInstance(reference.getType());
    }
}

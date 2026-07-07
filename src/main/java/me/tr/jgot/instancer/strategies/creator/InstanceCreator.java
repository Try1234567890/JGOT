package me.tr.jgot.instancer.strategies.creator;

import me.tr.jgot.beans.components.executable.parameters.ArgumentsContainer;
import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.utility.cls.ClassUtil;

public interface InstanceCreator<T> {

    T create(ArgumentsContainer arguments);

    @SuppressWarnings("unchecked")
    default GenericType<? extends T> getType() {
        return (GenericType<? extends T>) ClassUtil.getArgument(getClass(), InstanceCreator.class, 0);
    }
}

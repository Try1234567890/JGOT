package me.tr.jgot.instancer.strategies.creator;

import me.tr.jgot.beans.components.executable.constructor.GenericConstructor;
import me.tr.jgot.exceptions.InstancerException;
import me.tr.jgot.registries.Registry;
import me.tr.jgot.utility.Logger;

public class InstanceCreatorProvider extends Registry<Class<?>, InstanceCreator<?>> {

    private InstanceCreatorProvider() {
    }

    private static class Holder {
        private static final InstanceCreatorProvider INSTANCE = new InstanceCreatorProvider();
    }

    private static InstanceCreatorProvider getInstance() {
        return Holder.INSTANCE;
    }

    public static InstanceCreator<?> getCreator(Class<? extends InstanceCreator<?>> cls) {
        if (hasCreator(cls)) {
            Logger.debug(cls + " instance creator already instanced.");
            return getInstance().get(cls);
        }

        Logger.debug(cls + " instance creator has not been instanced yet. Instancing...");
        try {
            GenericConstructor<? extends InstanceCreator<?>> constructor = new GenericConstructor<>(cls.getDeclaredConstructor());
            InstanceCreator<?> newInstanceCreator = constructor.getInvoker().invoke();
            return newCreator(cls, newInstanceCreator);
        } catch (NoSuchMethodException e) {
            throw new InstancerException("Cannot retrieve creator of " + cls.getName() + " because doesn't have an no-parameters constructor. " +
                    "Make sure there is a constructor with any access-modifier and without parameters in " + cls.getName());
        }

    }

    private static boolean hasCreator(Class<?> cls) {
        return getInstance().containsKey(cls);
    }

    private static InstanceCreator<?> newCreator(Class<?> cls, InstanceCreator<?> creator) {
        getInstance().register(cls, creator);
        return creator;
    }
}

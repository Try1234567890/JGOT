package me.tr.jgot.beans.components.executable.constructor;

import me.tr.jgot.beans.components.executable.GenericExecutable;
import me.tr.jgot.beans.components.executable.parameters.GenericParameter;
import me.tr.jgot.beans.components.type.GenericType;

import java.lang.reflect.Constructor;

@SuppressWarnings("unchecked")
public class GenericConstructor<T> extends GenericExecutable {

    /*For Canonical Constructor*/
    GenericConstructor(GenericConstructor<?> constructor, GenericParameter[] parameters) {
        super(constructor.getRawExecutable(), constructor.getDeclaring(),
                constructor.getType(), parameters, /*instance*/null, constructor.getInvoker());
    }

    public GenericConstructor(Constructor<T> rawExecutable) {
        super(null, rawExecutable, (ex) -> ConstructorInvoker.of((GenericConstructor<T>) ex));
    }


    @Override
    protected Constructor<T> getRawExecutable() {
        return (Constructor<T>) super.getRawExecutable();
    }

    @Override
    public GenericType<T> getDeclaring() {
        return (GenericType<T>) super.getDeclaring();
    }

    @Override
    public GenericType<T> getType() {
        return getDeclaring();
    }

    @Override
    public ConstructorInvoker<T> getInvoker() {
        return (ConstructorInvoker<T>) super.getInvoker();
    }
}

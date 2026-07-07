package me.tr.jgot.beans.components;

import me.tr.jgot.beans.components.type.GenericType;

public interface Component extends AnnotatedComponent, NamedComponent {

    int getModifiers();

    GenericType<?> getType();
}

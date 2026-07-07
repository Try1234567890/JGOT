package me.tr.jgot.beans.components;

public interface InstanceComponent {

    Object getInstance();

    default boolean hasInstance() {
        return getInstance() != null;
    }
}

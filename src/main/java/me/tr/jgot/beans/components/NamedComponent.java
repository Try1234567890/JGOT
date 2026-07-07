package me.tr.jgot.beans.components;

public interface NamedComponent {

    String NO_NAME = "";

    String getRawName();

    String getName();

    default boolean hasName() {
        return getName() != null && !getName().equals(NO_NAME);
    }

}

package me.tr.jgot.translator.handlers.impls.rawObject.fieldsRetriever;

import me.tr.jgot.beans.components.fields.GenericField;

import java.util.List;
import java.util.function.Predicate;

public interface GenericFieldsRetriever {

    /**
     * Retrieve all fields of the {@code instance} that matches the {@code predicate}
     * and create a new {@link GenericField} for each.
     *
     * @param instance The instance to retrieve fields from.
     * @param predicate The predicate to respect.
     * @return The List of retrieved {@link GenericField}.
     * @throws NullPointerException if one of {@code instance} or {@code predicare} is null.
     */
    List<GenericField> getFields(Object instance, Predicate<GenericField> predicate);


    /**
     * Retrieve all fields of the {@code instance} and create a new {@link GenericField} for each.
     *
     * @param instance The instance to retrieve fields from.
     * @return The List of retrieved {@link GenericField}.
     */
    default List<GenericField> getFields(Object instance) {
        return getFields(instance, f -> true);
    }
}

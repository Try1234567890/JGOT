package me.tr.jgot.beans.components;

import me.tr.jgot.exceptions.GenericError;
import me.tr.jgot.utility.Logger;
import me.tr.utilities.validators.Preconditions;

import java.lang.reflect.AccessibleObject;
import java.util.function.Supplier;

public class ComponentUtils {

    private ComponentUtils() {

    }


    /**
     * Check the provided instance for a component.<p>
     * This method performs checks to ensure that the instance can be used to access to the component.
     * <p>
     * The performed checks are:
     * <ol>
     *     <li>If {@code instance} is {@code null} and {@code isStatic} is {@code false}, the instance is invalid and an {@link IllegalStateException} is thrown.</li>
     *     <li>If the {@code componentType} is not assignable from the {@code instance}, the instance is invalid and an {@link IllegalArgumentException} is thrown.</li>
     *     <li>If the {@code instance} is {@code not null} and {@code isStatic} is {@code true}, the instance is invalid and {@code null} is returned.</li>
     * </ol>
     * If none of the checks above are been execute, the instance is {@code valid} and itself is returned.
     *
     * @param expectedType   The expected instance type.
     * @param instance       The instance to check.
     * @param isStatic       If the component can be called from a static context (E.g.: Constructors, static fields or static methods).
     * @param toSimpleString The string representation of the component.
     * @return The checked instance for this object.
     * @throws IllegalStateException    if instance is null and component is not static.
     * @throws IllegalArgumentException if expected type is not assignable from the instance.
     */
    public static Object checkInstance(Class<?> expectedType, Object instance, boolean isStatic, Supplier<String> toSimpleString) {
        Preconditions.parameterNotNull(expectedType, "expectedType");
        Preconditions.parameterNotNull(toSimpleString, "toSimpleString");

        if (instance == null && !isStatic) {
            throw new IllegalStateException("No instance has provided for the non-static component " + toSimpleString.get());
        }

        if (instance != null) {
            if (expectedType.isAssignableFrom(instance.getClass())) {
                throw new IllegalArgumentException("The provided instance cannot be an instance of declaring class of "
                        + toSimpleString.get() + ". The declaring class is " + expectedType.getTypeName() +
                        "; The instance type is " + instance.getClass().getTypeName());
            }

            if (isStatic) {
                Logger.debug("An instance is provided for the static component " + toSimpleString.get() + ". Ignoring it.");
                return null;
            }
        }

        return instance;
    }


    /**
     * Make the provided {@code component} accessible from the {@code instance}.
     *
     * @param component      The component to set accessible.
     * @param instance       The instance of the component, or {@code null} for non-instance members (E.g.: static components or constructor)
     * @param toSimpleString The string representation of the component.
     */
    public static void setAccessible(AccessibleObject component, Object instance, Supplier<String> toSimpleString) {
        Preconditions.parameterNotNull(component, "component");
        Preconditions.parameterNotNull(toSimpleString, "toSimpleString");

        if (!component.canAccess(instance)) {
            try {
                component.setAccessible(true);
                Logger.debug(toSimpleString.get() + " is now accessible.");
            } catch (Exception e) {
                throw new GenericError("Cannot set " + toSimpleString.get() + " accessible from instance " + instance, e);
            }
        }
    }
}

package me.tr.jgot.beans.components;

import me.tr.jgot.exceptions.GenericError;
import me.tr.jgot.utility.priority.Prioritized;

import java.lang.annotation.Annotation;
import java.util.Optional;

/**
 * An annotated component represent a type component that can be
 * annotated with {@code Java Annotations}.
 * <p>
 * In Java all type components can be annotated with @Annotations,
 * for this reason the generic interface {@link Component} that
 * represent any component extends this.
 */
public interface AnnotatedComponent {

    /**
     * Retrieve the annotations of this component.
     *
     * @return the annotations of this component.
     */
    Annotation[] getAnnotations();

    /**
     * Checks if this component has the annotation of type {@code annCls}.
     *
     * @param annCls The annotation class.
     * @return {@code true} if the component has the annotation, otherwise {@code false}.
     */
    boolean hasAnnotation(Class<? extends Annotation> annCls);

    /**
     * Checks if the component or any other components that
     * are assignable to the component itself are annotated with
     * the annotation of type {@code annCls}.
     * <p>
     * Component {@code A} is assignable from another component {@code B} if
     * {@code A} contains {@code B}.<p>
     * For example:
     * <ul>
     *     <li>The declaring class of a field is assignable from the field itself;</li>
     *     <li>The declaring class of an executable is assignable from the executable itself;</li>
     *     <li>The declaring executable of a parameter is assignable from the parameter itself;</li>
     * </ul>
     *
     * @param annCls The annotation class.
     * @return the {@link AnnotationPosition} if the annotation is found, otherwise {@code null}.
     */
    AnnotatedComponent.AnnotationPosition isAnnotationAssignable(Class<? extends Annotation> annCls);

    /**
     * Retrieve the annotation of type {@code annCls} from the component.
     *
     * @param annCls The annotation class.
     * @return The Optional instance of the found annotation.
     * @param <A> The annotation type.
     */
    <A extends Annotation> Optional<A> getAnnotation(Class<A> annCls);

    /**
     * Retrieve the annotation of type {@code annCls} from the component.
     *
     * @param annCls The annotation class.
     * @return The annotation instance if is found, otherwise {@code null}.
     * @param <A> The annotation type.
     */
    default <A extends Annotation> A getAnnotationOrNull(Class<A> annCls) {
        return getAnnotation(annCls).orElse(null);
    }

    /**
     * Retrieve the annotation of type {@code annCls} from the component.
     *
     * @param annCls The annotation class.
     * @return The annotation instance.
     * @param <A> The annotation type.
     * @throws GenericError if the annotation is not found.
     */
    default <A extends Annotation> A getAnnotationOrThrown(Class<A> annCls) {
        return getAnnotation(annCls).orElseThrow(() -> new GenericError("The annotation " + annCls + " is not present on " + this));
    }

    /**
     * Retrieve the annotation of type {@code annClass} from the component
     * or any other components that are assignable to the component itself.
     * <p>
     * Component {@code A} is assignable from another component {@code B} if
     * {@code A} contains {@code B}.<p>
     * For example:
     * <ul>
     *     <li>The declaring class of a field is assignable from the field itself;</li>
     *     <li>The declaring class of an executable is assignable from the executable itself;</li>
     *     <li>The declaring executable of a parameter is assignable from the parameter itself;</li>
     * </ul>
     *
     * @param annCls The annotation class.
     * @param position The annotation position.
     * @return The annotation instance if is found, otherwise {@code null}.
     * @param <A> The annotation type.
     */
    <A extends Annotation> Optional<A> getAssignableAnnotation(Class<A> annCls, AnnotationPosition position);

    default <A extends Annotation> Optional<A> getAssignableAnnotation(Class<A> annCls) {
        AnnotationPosition pos = isAnnotationAssignable(annCls);
        if (pos == null) return Optional.empty();
        return getAssignableAnnotation(annCls, pos);
    }

    /**
     * Retrieve the annotation of type {@code annClass} from the component
     * or any other components that are assignable to the component itself.
     * <p>
     * Component {@code A} is assignable from another component {@code B} if
     * {@code A} contains {@code B}.<p>
     * For example:
     * <ul>
     *     <li>The declaring class of a field is assignable from the field itself;</li>
     *     <li>The declaring class of an executable is assignable from the executable itself;</li>
     *     <li>The declaring executable of a parameter is assignable from the parameter itself;</li>
     * </ul>
     *
     * @return The annotation instance if is found, otherwise {@code null}.
     * @param annCls The annotation class.
     * @param <A> The annotation type.
     */
    default <A extends Annotation> A getAssignableAnnotationOrNull(Class<A> annCls) {
        return getAnnotation(annCls).orElse(null);
    }

    /**
     * Retrieve the annotation of type {@code annClass} from the component
     * or any other components that are assignable to the component itself.
     * <p>
     * Component {@code A} is assignable from another component {@code B} if
     * {@code A} contains {@code B}.<p>
     * For example:
     * <ul>
     *     <li>The declaring class of a field is assignable from the field itself;</li>
     *     <li>The declaring class of an executable is assignable from the executable itself;</li>
     *     <li>The declaring executable of a parameter is assignable from the parameter itself;</li>
     * </ul>
     *
     * @return The annotation instance.
     * @param annCls The annotation class.
     * @param <A> The annotation type.
     */
    default <A extends Annotation> A getAssignableAnnotationOrThrown(Class<A> annCls) {
        return getAnnotation(annCls).orElseThrow(() -> new GenericError("The annotation " + annCls + " is not present on " + this + " and its assignable components."));
    }

    /**
     * Returns a detailed, structured string representation of the component's current state.
     * <p>
     * This method is primarily intended for system diagnostics, such as ERROR or WARN logs,
     * to provide complete visibility into the object's internal state during failures.
     * </p>
     *
     * @return a comprehensive, structured string depicting the full state of this component.
     */
    @Override
    String toString();

    /**
     * Returns a concise string representation that uniquely identifies this component.
     * <p>
     * This method is intended for high-level diagnostics, such as DEBUG or INFO logs,
     * where quick identification is required without flooding the logs with full state details.
     * </p>
     *
     * @return a minimal, unique identifying string for this component.
     */
    String toSimpleString();

    enum AnnotationPosition implements Prioritized<AnnotationPosition> {

        CLASS(4),
        FIELD(3),
        TYPE(2),
        EXECUTABLE(1),
        PARAMETER(0);

        private final int priority;

        AnnotationPosition(int priority) {
            this.priority = priority;
        }

        @Override
        public int priority() {
            return priority;
        }

        public String asString(Component component) {
            return name() + " of " + component;
        }
    }
}

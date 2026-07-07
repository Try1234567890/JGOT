package me.tr.jgot.beans.components.fields;

import me.tr.jgot.annotations.naming.Naming;
import me.tr.jgot.annotations.naming.NamingStrategyApplier;
import me.tr.jgot.utility.Logger;
import me.tr.utilities.validators.Preconditions;

import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Predicate;

public class FieldNamingStrategyApplier {
    public static final Set<PredicateNamingStrategyApplier> APPLIERS = new HashSet<>();
    private final Field field;


    public FieldNamingStrategyApplier(Field field) {
        this.field = Preconditions.parameterNotNull(field, "field");
    }

    public Field getField() {
        return field;
    }

    public String apply() {
        for (PredicateNamingStrategyApplier applier : APPLIERS) {
            if (applier.test(getField())) {
                Logger.debug("Using NamingStrategyApplier " + applier.name() + " for " + field);
                return applier.apply(getField().getName());
            }
        }

        if (getField().isAnnotationPresent(Naming.class)) {
            Naming naming = getField().getAnnotation(Naming.class);
            return apply(naming.strategy().getApplier());
        }

        return getField().getName();
    }

    public String apply(NamingStrategyApplier strategy) {
        String name = getField().getName();

        if (strategy == null) {
            Logger.warn("Should not provide null NamingStrategyApplier, instead use NamingStrategy#NONE.");
            return name;
        }


        return strategy.apply(name);
    }

    public interface PredicateNamingStrategyApplier extends NamingStrategyApplier, Predicate<Field> {

        default String name() {
            return getClass().getSimpleName();
        }

    }

}

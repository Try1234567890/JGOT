package me.tr.jgot.beans.components.executable.parameters;

import me.tr.jgot.beans.components.executable.constructor.GenericConstructor;
import me.tr.jgot.beans.components.type.GenericType;
import me.tr.utilities.validators.Preconditions;

import java.lang.reflect.Parameter;
import java.lang.reflect.RecordComponent;

public class RecordParameter extends GenericParameter {

    private RecordParameter(GenericConstructor<?> declaring,
                            Parameter rawParameter,
                            GenericType<?> type,
                            String name) {
        super(declaring, rawParameter, type, name);
    }

    public static RecordParameter of(GenericConstructor<?> constructor,
                                     RecordComponent component,
                                     int parameterIndex) {
        Preconditions.parameterNotNull(constructor, "constructor");
        Preconditions.parameterNotNull(component, "component");
        Preconditions.check(parameterIndex < 0, "the parameterIndex is negative");
        Preconditions.check(parameterIndex > constructor.getParametersCount(), "the parameterIndex is out of bounds of " + constructor.getParametersCount());

        GenericParameter parameter = constructor.getParameters()[parameterIndex];
        String name = component.getName();
        return new RecordParameter(constructor, parameter.rawParameter, parameter.getType(), name);
    }
}

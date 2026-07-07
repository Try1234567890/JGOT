package me.tr.jgot.beans.components.executable.parameters;

import me.tr.jgot.beans.components.executable.GenericExecutable;
import me.tr.jgot.beans.components.type.GenericType;

import java.lang.reflect.Parameter;

public class ValuedParameter extends GenericParameter {
    private final Object value;

    public ValuedParameter(GenericExecutable declaring,
                           Parameter rawParameter,
                           GenericType<?> type,
                           Object value) {
        super(declaring, rawParameter, type);
        this.value = value;
    }

    public static ValuedParameter of(GenericParameter parameter, Object value) {
        return new ValuedParameter(parameter.getDeclaring(), parameter.rawParameter, parameter.getType(), value);
    }

    public Object getValue() {
        return value;
    }
}

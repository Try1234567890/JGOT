package me.tr.jgot.beans.components.executable.parameters;

import me.tr.jgot.annotations.filters.Essential;
import me.tr.jgot.beans.components.AnnotatedComponent;
import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.deserializer.Deserializer;
import me.tr.jgot.exceptions.DeserializationException;
import me.tr.jgot.exceptions.ParameterMappingException;
import me.tr.jgot.utility.Logger;
import me.tr.utilities.validators.Preconditions;

import java.util.Arrays;

public class ExecutableArguments {
    private final ArgumentsContainer rawArguments;
    private final Deserializer deserializer;

    public ExecutableArguments(ArgumentsContainer rawArguments, Deserializer deserializer) {
        this.rawArguments = rawArguments;
        this.deserializer = deserializer;
    }

    public ArgumentsContainer getRawArguments() {
        return rawArguments;
    }

    public Deserializer getDeserializer() {
        return deserializer;
    }

    public boolean isEmpty() {
        return rawArguments.isEmpty();
    }

    public ValuedParameter[] with(GenericParameter[] parameters) throws ParameterMappingException, DeserializationException {
        Preconditions.parameterNotNull(parameters, "parameters");
        ValuedParameter[] arguments = new ValuedParameter[parameters.length];

        for (int i = 0; i < parameters.length; i++) {
            GenericParameter parameter = parameters[i];
            Preconditions.parameterNotNull(parameter, "parameter");
            Object parameterValue = getValue(parameter);
            arguments[i] = ValuedParameter.of(parameter, parameterValue);
        }

        return arguments;
    }

    public Object[] withValues(GenericParameter[] parameters) throws ParameterMappingException, DeserializationException {
        return Arrays.stream(with(parameters)).map(ValuedParameter::getValue).toArray();
    }

    private Object getValue(GenericParameter parameter) throws ParameterMappingException, DeserializationException {
        Preconditions.parameterNotNull(parameter, "parameter");

        GenericType<?> paramType = parameter.getType();
        Object rawValue = getRawValue(parameter);

        if (rawValue == null) {
            Logger.debug("The raw value of " + parameter + " is null.");
            return null;
        }

        return getDeserializer().translate(rawValue, paramType);
    }

    private Object getRawValue(GenericParameter parameter) {
        if (!parameter.hasName()) {
            throw new ParameterMappingException("Cannot resolve the " + parameter.toSimpleString() + " name. " +
                    "Make sure that the parameter names are accessible at runtime with the @Name annotation " +
                    "or via '-parameters' JVM flag.");
        }

        String parameterName = parameter.getName();
        GenericType<?> paramType = parameter.getType();
        Object rawValue = getRawArguments().get(parameterName);

        if (rawValue == null && !canBeNull(parameter)) {
            throw new ParameterMappingException("Cannot resolve the raw value of " + parameter.toSimpleString() + ". " +
                    "The found raw value is null but the parameter cannot be null because it is " +
                    (paramType.isPrimitive() ? "primitive." : "annotated with @Essential."));
        }

        return rawValue;
    }

    private boolean canBeNull(GenericParameter parameter) {
        if (parameter.getType().isPrimitive()) return false;

        AnnotatedComponent.AnnotationPosition pos = parameter.isAnnotationAssignable(Essential.class);

        return pos != AnnotatedComponent.AnnotationPosition.PARAMETER
                && pos != AnnotatedComponent.AnnotationPosition.FIELD
                && pos != AnnotatedComponent.AnnotationPosition.CLASS;
    }
}


















package me.tr.jgot.beans.components.executable.constructor;

import me.tr.jgot.beans.components.executable.parameters.RecordParameter;
import me.tr.jgot.exceptions.GenericError;
import me.tr.utilities.validators.Preconditions;

import java.lang.reflect.Constructor;
import java.lang.reflect.RecordComponent;
import java.util.Arrays;

public class CanonicalConstructor<T> extends GenericConstructor<T> {


    CanonicalConstructor(GenericConstructor<?> constructor, RecordParameter[] parameters) {
        super(constructor, parameters);
    }

    @Override
    public RecordParameter[] getParameters() {
        return (RecordParameter[]) super.getParameters();
    }

    public static <T> CanonicalConstructor<T> of(Class<T> recordClass) {
        Preconditions.parameterNotNull(recordClass, "recordClass");
        Preconditions.check(recordClass.isRecord(), "The " + recordClass.getName() + " is not a record class.");

        RecordComponent[] components = recordClass.getRecordComponents();
        Constructor<T> rawConstructor = getCanonicalConstructor(recordClass, components);
        GenericConstructor<T> constructor = new GenericConstructor<>(rawConstructor);
        RecordParameter[] parameters = getParameters(constructor, components);

        return new CanonicalConstructor<>(constructor, parameters);
    }

    private static RecordParameter[] getParameters(GenericConstructor<?> constructor,
                                                   RecordComponent[] components) {
        RecordParameter[] parameters = new RecordParameter[components.length];

        for (int i = 0; i < components.length; i++) {
            RecordComponent component = components[i];
            RecordParameter parameter = RecordParameter.of(constructor, component, i);
            parameters[i] = parameter;
        }

        return parameters;
    }

    private static <T> Constructor<T> getCanonicalConstructor(Class<T> cls, RecordComponent[] components) {
        try {
            Class<?>[] componentsType = getComponentsType(components);
            return cls.getConstructor(componentsType);
        } catch (NoSuchMethodException e) {
            // Should never happen, I think...
            throw new GenericError("Cannot find the canonical constructor of record class " + cls, e);
        }
    }

    private static Class<?>[] getComponentsType(RecordComponent[] components) {
        return Arrays.stream(components).map(RecordComponent::getType).toArray(Class[]::new);
    }
}























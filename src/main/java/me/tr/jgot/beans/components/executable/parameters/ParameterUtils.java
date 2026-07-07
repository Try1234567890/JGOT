package me.tr.jgot.beans.components.executable.parameters;

import me.tr.jgot.annotations.instancer.Name;
import me.tr.jgot.utility.Logger;

import java.lang.reflect.Field;
import java.lang.reflect.Parameter;

class ParameterUtils {

    private ParameterUtils() {

    }

    static Field getField(Parameter parameter, String name) {
        Class<?> declaring = parameter.getDeclaringExecutable().getDeclaringClass();

        Field field = null;
        if (name != null && !name.isEmpty()) {
            Logger.debug("Retrieving field for parameter " + name);
            field = retrieveField(declaring, name);
        }

        Name nameAnn = parameter.getAnnotation(Name.class);

        if (nameAnn != null) {
            Logger.debug("Found @Name annotation for field retrieving. Prioritizing user input.");
            String fieldName = (nameAnn.fieldName().isEmpty() || nameAnn.fieldName().equals("$VALUE$")) ? nameAnn.value() : nameAnn.fieldName();
            field = retrieveField(declaring, fieldName);
        }

        return field;
    }

    static Field retrieveField(Class<?> cls, String name) {
        try {
            return cls.getDeclaredField(name);
        } catch (Exception ignored) {
        }
        return null;
    }

    static String getName(Parameter parameter, String or) {
        Name nameAnn = parameter.getAnnotation(Name.class);

        if (nameAnn != null) {
            Logger.debug("Found @Name annotation for name resolving. Prioritizing user input.");
            return nameAnn.value();
        }

        if (parameter.isNamePresent()) {
            Logger.debug("Parameter names are enabled. Retrieving parameter name.");
            return parameter.getName();
        }

        Logger.debug("Cannot retrieve parameter name. This can cause errors.");
        return or;
    }
}

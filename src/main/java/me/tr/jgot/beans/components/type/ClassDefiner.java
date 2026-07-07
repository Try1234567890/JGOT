package me.tr.jgot.beans.components.type;

import me.tr.jgot.exceptions.GenericError;
import me.tr.jgot.utility.Logger;
import me.tr.jgot.utility.cls.ClassUtil;

import java.lang.reflect.*;

@SuppressWarnings("unchecked")
public class ClassDefiner {

    private ClassDefiner() {
    }

    public static <T> Class<T> define(Type type) {
        if (type instanceof Class<?> cls) {
            Logger.debug("The type to define is already a class.");
            return (Class<T>) cls;
        }
        if (type instanceof ParameterizedType pt) {
            Logger.debug("The type to define is a ParameterizedType, defining raw type.");
            return define(pt.getRawType());
        }
        if (type instanceof GenericArrayType gat) {
            Logger.debug("The type to define is a GenericArrayType, defining component type.");
            Class<?> component = define(gat.getGenericComponentType());
            return (Class<T>) component.arrayType();
        }
        if (type instanceof WildcardType wildcardType) {
            Logger.debug("The type to define is a WildcardType, defining bounds.");
            return defineWildcard(wildcardType);
        }
        if (type instanceof TypeVariable<?> typeVariable) {
            Logger.debug("The type to define is a TypeVariable, defining bounds.");
            return defineTypeVariable(typeVariable);
        }
        String name = type.getTypeName();
        return defineWithName(name);
    }


    private static <T> Class<T> defineTypeVariable(TypeVariable<?> typeVariable) {
        if (typeVariable.getBounds().length > 0) {
            Logger.debug("The type to define is a TypeVariable, defining bounds.");
            return define(typeVariable.getBounds()[0]);
        } else {
            Logger.debug("Cannot define class from WildcardType with no bounds.");
            return (Class<T>) Object.class;
        }
    }


    private static <T> Class<T> defineWildcard(WildcardType wildcardType) {
        if (wildcardType.getUpperBounds().length > 0) {
            Logger.debug("The type to define is a WildcardType, defining upper bounds.");
            return define(wildcardType.getUpperBounds()[0]);
        } else if (wildcardType.getLowerBounds().length > 0) {
            Logger.debug("The type to define is a WildcardType, defining lower bounds.");
            return define(wildcardType.getLowerBounds()[0]);
        } else {
            Logger.debug("Cannot define class from WildcardType with no bounds.");
            return (Class<T>) Object.class;
        }
    }

    private static <T> Class<T> defineWithName(String name) {
        String typeName = name;
        if (ClassUtil.hasGeneric(name)) {
            Logger.debug("Removing generics from '" + name + "' before defining class.");
            typeName = ClassUtil.removeGeneric(name);
        }

        if (name.endsWith("[]")) {
            String compName = getArrayComponentClassName(typeName);
            typeName = getArrayClassName(compName, getArraysAmount(typeName));
        }

        try {
            Class<?> cls = Class.forName(typeName, true, Thread.currentThread().getContextClassLoader());
            return (Class<T>) cls;
        } catch (ClassNotFoundException e) {
            throw new GenericError("Cannot define class with name '" + name + "'.", e);
        }
    }

    private static String getArrayClassName(String componentName, int arraysAmount) {
        return "[".repeat(arraysAmount) +
                switch (componentName) {
                    case "int" -> "I";
                    case "long" -> "J";
                    case "double" -> "D";
                    case "float" -> "F";
                    case "boolean" -> "Z";
                    case "char" -> "C";
                    case "byte" -> "B";
                    case "short" -> "S";
                    default -> "L" + componentName + ";";
                };

    }

    private static String getArrayComponentClassName(String arrayClassName) {
        int end = arrayClassName.indexOf('[');
        return arrayClassName.substring(0, end);
    }

    private static int getArraysAmount(String name) {
        int amount = 0;

        while (name.endsWith("[]")) {
            name = name.substring(0, name.length() - 2);
            amount++;
        }

        return amount;
    }
}















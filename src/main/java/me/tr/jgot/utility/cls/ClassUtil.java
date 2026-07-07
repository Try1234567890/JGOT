package me.tr.jgot.utility.cls;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.utility.Logger;
import me.tr.utilities.validators.Preconditions;
import me.tr.utilities.validators.ValidationUtils;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.*;

public class ClassUtil {
    private ClassUtil() throws InstantiationException {
        throw new InstantiationException("This utility class should not be instantiated!");
    }


    /**
     * Checks if the provided class name has generics.
     *
     * @param name The class name.
     * @return {@code true} if it has, otherwise {@code false}.
     */
    public static boolean hasGeneric(String name) {
        return !ValidationUtils.isNull(name)
                && name.contains("<") && name.contains(">");
    }

    public static String removeGeneric(String name) {
        if (!hasGeneric(name)) {
            Logger.LOGGER.debug("Class name '" + name + "' doesn't have generics.");
            return name;
        }

        int open = name.indexOf('<');
        return name.substring(0, open);
    }

    /**
     * Retrieves the type argument at the specified index from the given parameterized type.
     *
     * @param cls    The parameterized type to retrieve the argument from.
     * @param search The final class/interface where the generics value are declared.
     * @param index  The index of the type argument to retrieve.
     * @return The {@link GenericType} representing the argument at the specified index.
     * @throws IllegalArgumentException If the index is out of bounds for the type arguments array.
     */
    public static GenericType<?> getArgument(Class<?> cls, Class<?> search, int index) {
        Preconditions.simpleNotNull(cls, "cls is null");
        Preconditions.check(index >= 0, "index < 0");

        Type[] typeArguments = extractTypeArguments(searchSuperClass(cls, search));

        if (typeArguments.length <= index) {
            throw new IllegalArgumentException("Index " + index + " is out of bounds for type arguments array of length "
                    + typeArguments.length);
        }

        return GenericType.of(typeArguments[index]);
    }

    /**
     * Retrieves the first occurrence of a superclass or superinterface of {@code cls}
     * that matches the specified {@code search} type.
     *
     * @param cls    The class to start searching from.
     * @param search The class or interface to search for in the hierarchy.
     * @return The {@link ClassNode} representing the first matching superclass or superinterface.
     * @throws IllegalArgumentException If the {@code search} class is not assignable from {@code cls},
     *                                  or if it cannot be found within the hierarchy.
     */
    public static ClassNode searchSuperClass(Class<?> cls, Class<?> search) {
        Preconditions.parameterNotNull(cls, "cls");
        Preconditions.parameterNotNull(search, "search");

        if (!search.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Cannot find the searched class within the superclasses of the starting one " +
                    "because the search class is not assignable from the starting class.");
        }

        Deque<ClassNode> toCheck = new ArrayDeque<>();
        toCheck.push(ClassNode.root(cls, cls));

        while (!toCheck.isEmpty()) {
            ClassNode current = toCheck.pop();
            if (current.is(Object.class)) {
                continue;
            }

            if (current.is(search)) {
                return current;
            } else {
                ClassNode[] interfaces = current.getInterfaces();
                for (ClassNode anInterface : interfaces) {
                    toCheck.push(anInterface);
                }
            }

            if (!current.isInterface()) {
                ClassNode superCls = current.getSuperclass();
                toCheck.push(superCls);
            }
        }

        throw new IllegalArgumentException("The algorithm did not find " + search.getName() + " within the hierarchy of " + cls.getName());
    }

    /**
     * Extracts and resolves the actual type arguments of the given {@link ClassNode}
     * by walking up and down its inheritance chain.
     *
     * @param node The {@link ClassNode} target whose type arguments need to be extracted.
     * @return An array of {@link Type} objects representing the resolved type arguments.
     */
    public static Type[] extractTypeArguments(ClassNode node) {
        Preconditions.parameterNotNull(node, "node");

        // Reconstruct the chain from root to target (reverse order relative to "provenience")
        Deque<ClassNode> chain = new ArrayDeque<>();
        ClassNode curr = node;
        while (curr != null) {
            chain.push(curr); // push inserts at the head, resulting in: root...target
            curr = curr.getProvenience();
        }

        // Map to track the resolution of TypeVariables as we traverse down the chain.
        // Key: TypeVariable declared by a class/interface in the chain.
        // Value: Concrete Type (or another TypeVariable to be resolved later) substituted by the subclass.
        Map<TypeVariable<?>, Type> resolution = new HashMap<>();

        // Iterate from the second element of the chain (the first "child" after the root) down to the target.
        // For each node, node.getType() represents how THAT specific node is parameterized as seen by its
        // provenience (which is how ClassNode.child(...) builds it in getSuperclass()/getInterfaces()).
        // Therefore, the formal parameters used to map actual arguments are those declared by the node's raw class.
        for (ClassNode current : chain) {
            if (current.isRoot())
                continue; // The root node does not have a parameterized parent type; it is the starting raw Class

            resolveLevel(current.getRawClass(), current.getType(), resolution);
        }

        // Now, node.getType() contains the type arguments (potentially still TypeVariables)
        // with which the target node itself was declared by its immediate child.
        // We need to retrieve the type arguments of the TARGET NODE, meaning those declared
        // on its own interface/class (the formal parameters), fully resolved using the map.
        TypeVariable<?>[] formalParams = node.getRawClass().getTypeParameters();
        Type[] result = new Type[formalParams.length];

        for (int i = 0; i < formalParams.length; i++) {
            result[i] = resolveRecursively(formalParams[i], resolution);
        }

        return result;
    }

    /**
     * Updates the resolution map by mapping how a "declaringClass" was extended or
     * implemented via "typeAsExtended" (either a ParameterizedType or a raw Class).
     */
    private static void resolveLevel(Class<?> declaringClass, Type typeAsExtended, Map<TypeVariable<?>, Type> resolution) {
        if (!(typeAsExtended instanceof ParameterizedType parameterized)) {
            // Raw type, without generics (e.g., "implements Comparable" instead of "implements Comparable<T>")
            return;
        }

        TypeVariable<?>[] formalParams = declaringClass.getTypeParameters();
        Type[] actualArgs = parameterized.getActualTypeArguments();

        for (int i = 0; i < formalParams.length; i++) {
            Type actual = actualArgs[i];

            // If the actual argument is a TypeVariable already present in the map
            // (meaning it depends on a higher level), resolve it immediately to keep the map clean.
            if (actual instanceof TypeVariable<?> tv && resolution.containsKey(tv)) {
                actual = resolution.get(tv);
            }

            resolution.put(formalParams[i], actual);
        }
    }

    /**
     * Recursively follows the chain of substitutions in the map until it finds a concrete Type
     * (or until no further substitutions are available, returning the last unresolved TypeVariable).
     */
    private static Type resolveRecursively(Type type, Map<TypeVariable<?>, Type> resolution) {
        Type current = type;
        Set<Type> seen = new HashSet<>(); // Guard against unexpected cyclic dependencies

        while (current instanceof TypeVariable<?> tv
                && resolution.containsKey(tv) && seen.add(current)) {
            current = resolution.get(tv);
        }

        return current;
    }
}
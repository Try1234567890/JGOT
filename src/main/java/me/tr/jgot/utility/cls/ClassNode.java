package me.tr.jgot.utility.cls;

import me.tr.utilities.validators.Preconditions;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Type;

public class ClassNode {
    private final ClassNode provenience;
    private final Class<?> cls;
    private final Type type;
    private final int depth;

    private ClassNode(@Nullable ClassNode provenience, @NotNull Class<?> cls, @NotNull Type type) {
        this.provenience = provenience;
        this.cls = Preconditions.parameterNotNull(cls, "cls");
        this.type = Preconditions.parameterNotNull(type, "type");
        this.depth = provenience == null ? 0 : provenience.depth + 1;
    }
    
    public static ClassNode root(Class<?> cls, Type type) {
        return new ClassNode(null, cls, type);
    }

    public ClassNode child(Class<?> cls, Type type) {
        return new ClassNode(this, cls, type);
    }

    public boolean isRoot() {
        return provenience == null;
    }

    public ClassNode getProvenience() {
        return provenience;
    }

    public Type getType() {
        return type;
    }

    public Class<?> getRawClass() {
        return cls;
    }

    public ClassNode getSuperclass() {
        Class<?> classSuperclass = cls.getSuperclass();
        Type genericSuperclass = cls.getGenericSuperclass();
        return child(classSuperclass, genericSuperclass);
    }

    public ClassNode[] getInterfaces() {
        Class<?>[] classInterfaces = cls.getInterfaces();
        Type[] genericInterfaces = cls.getGenericInterfaces();
        ClassNode[] interfaces = new ClassNode[classInterfaces.length];

        for (int i = 0; i < interfaces.length; i++) {
            interfaces[i] = child(classInterfaces[i], genericInterfaces[i]);
        }

        return interfaces;
    }

    public boolean is(Class<?> cls) {
        return this.cls.equals(cls);
    }

    public boolean isInterface() {
        return cls.isInterface();
    }

    public int getDepth() {
        return depth;
    }
}
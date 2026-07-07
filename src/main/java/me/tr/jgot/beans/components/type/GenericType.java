package me.tr.jgot.beans.components.type;

import me.tr.jgot.beans.components.AnnotatedComponent;
import me.tr.jgot.beans.components.Component;
import me.tr.jgot.utility.Wrappers;
import me.tr.utilities.validators.Preconditions;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class GenericType<T> implements Component {
    public static final GenericType<Object> OBJECT = new GenericType<>(Object.class);
    public static final GenericType<Map<String, Object>> RAW_OBJECT = GenericType.of((Type) Map.class, String.class, Object.class);
    private final Type type;
    private final Type rawType;
    private final Class<T> typeClass;
    private final GenericTypeArgument<?>[] args;

    protected GenericType(Type type, GenericTypeArgument<?>[] args) {
        this.type = Preconditions.parameterNotNull(type, "type");
        this.rawType = type instanceof ParameterizedType pt ? pt.getRawType() : type;
        this.typeClass = ClassDefiner.define(type);
        this.args = Preconditions.parameterNotNull(args, "args");
    }

    protected GenericType(Type type) {
        this(type, ArgumentsResolver.resolve(type));
    }

    public static <T> GenericType<T> of(Class<T> type, Type... args) {
        return new GenericType<>(type, Arrays.stream(args).map(arg -> new GenericTypeArgument<>(arg,
                ArgumentsResolver.resolve(arg))).toArray(GenericTypeArgument[]::new));
    }

    public static <T> GenericType<T> of(Class<T> type, Class<?>... args) {
        return new GenericType<>(type, Arrays.stream(args).map(arg -> new GenericTypeArgument<>(arg,
                ArgumentsResolver.resolve(arg))).toArray(GenericTypeArgument[]::new));
    }

    public static <T> GenericType<T> of(Type type, Type... args) {
        return new GenericType<>(type, Arrays.stream(args).map(arg -> new GenericTypeArgument<>(arg,
                ArgumentsResolver.resolve(arg))).toArray(GenericTypeArgument[]::new));
    }

    public static <T> GenericType<T> of(Type type, Class<?>... args) {
        return new GenericType<>(type, Arrays.stream(args).map(arg -> new GenericTypeArgument<>(arg,
                ArgumentsResolver.resolve(arg))).toArray(GenericTypeArgument[]::new));
    }

    public static <T> GenericType<T> of(Class<T> type) {
        return new GenericType<>(type);
    }

    public static <T> GenericType<T> of(Type type) {
        return new GenericType<>(type);
    }

    @SuppressWarnings("unchecked")
    public static <T> GenericType<T> of(Object obj) {
        return obj == null ? (GenericType<T>) OBJECT : new GenericType<>(obj.getClass());
    }

    @Override
    public GenericType<?> getType() {
        return this;
    }

    public Type getGenericType() {
        return type;
    }

    public Type getRawType() {
        return rawType;
    }

    public Class<T> getTypeClass() {
        return typeClass;
    }

    public String getSimpleClassName() {
        return getTypeClass().getSimpleName();
    }

    public String getClassName() {
        return getTypeClass().getName();
    }

    public String getTypeName() {
        return getGenericType().getTypeName();
    }

    public GenericTypeArgument<?>[] getArgs() {
        return args;
    }

    public Optional<GenericTypeArgument<?>> getArgumentAt(int index) {
        return (index < 0 || index > getArgs().length) ? Optional.empty() : Optional.of(getArgs()[index]);
    }

    public GenericTypeArgument<?> getArgumentAtOrThrow(int index) {
        return getArgumentAt(index).orElseThrow(() -> new IndexOutOfBoundsException("The type has " + getArgs().length + " arguments, cannot retrieve the argument at index " + index));
    }

    public GenericTypeArgument<?> getArgumentAtOrNull(int index) {
        return getArgumentAt(index).orElse(null);
    }

    public GenericTypeArgument<?> getArgumentAtOrDefault(int index, Class<?> cls) {
        return getArgumentAt(index).orElse(new GenericTypeArgument<>(cls, new GenericTypeArgument[0]));
    }

    @Override
    public int getModifiers() {
        return typeClass.getModifiers();
    }

    @Override
    public Annotation[] getAnnotations() {
        return typeClass.getAnnotations();
    }

    @Override
    public boolean hasAnnotation(Class<? extends Annotation> annCls) {
        return typeClass.isAnnotationPresent(annCls);
    }

    @Override
    public AnnotatedComponent.AnnotationPosition isAnnotationAssignable(Class<? extends Annotation> annCls) {
        return hasAnnotation(annCls) ? AnnotationPosition.CLASS : null;
    }

    @Override
    public <A extends Annotation> Optional<A> getAssignableAnnotation(Class<A> annCls, AnnotationPosition position) {
        return position == AnnotationPosition.CLASS ? getAnnotation(annCls) : Optional.empty();
    }

    @Override
    public <A extends Annotation> Optional<A> getAnnotation(Class<A> annCls) {
        return Optional.ofNullable(typeClass.getAnnotation(annCls));
    }

    @Override
    public <A extends Annotation> Optional<A> getAssignableAnnotation(Class<A> annCls) {
        return getAnnotation(annCls);
    }

    @Override
    public String getRawName() {
        return type.getClass().getName();
    }

    @Override
    public String getName() {
        return type.getTypeName();
    }

    public GenericType<?> asWrapper() {
        Class<?> newClass = Wrappers.getWrapper(getTypeClass());
        return new GenericType<>(newClass, getArgs());
    }

    public GenericType<? extends T[]> asArray() {
        GenericTypeArgument<?>[] newArguments = new GenericTypeArgument[]{new GenericTypeArgument<>(getTypeClass(), getArgs())};
        return new GenericType<>(getTypeClass().arrayType(), newArguments);
    }

    public boolean isRecord() {
        return getTypeClass().isRecord();
    }

    public boolean isArray() {
        return getTypeClass().isArray();
    }

    public boolean isWrapper() {
        return Wrappers.isWrapper(getTypeClass());
    }

    public boolean isPrimitive() {
        return Wrappers.isPrimitive(getTypeClass());
    }

    public boolean is(TypeReference<?> reference) {
        return is(reference.getType());
    }

    public boolean is(GenericType<?> type) {
        return is(type.getTypeClass());
    }

    public boolean is(Class<?> cls) {
        return getTypeClass() == cls;
    }

    public boolean isAssignableFrom(TypeReference<?> reference) {
        return isAssignableFrom(reference.getType());
    }

    public boolean isAssignableFrom(GenericType<?> type) {
        return isAssignableFrom(type.getTypeClass());
    }

    public boolean isAssignableFrom(Class<?> cls) {
        /* Get wrapper returns the wrapper class if is a
         * primitive type, otherwise returns the input class.
         */
        Class<?> thisWrapper = Wrappers.getWrapper(getTypeClass());
        Class<?> clsWrapper = Wrappers.getWrapper(cls);

        return thisWrapper.isAssignableFrom(clsWrapper);
    }

    public boolean isAssignableTo(TypeReference<?> reference) {
        return isAssignableTo(reference.getType());
    }

    public boolean isAssignableTo(GenericType<?> type) {
        return isAssignableTo(type.getTypeClass());
    }

    public boolean isAssignableTo(Class<?> cls) {
        /* Get wrapper returns the wrapper class if is a
         * primitive type, otherwise returns the input class.
         */
        Class<?> thisWrapper = Wrappers.getWrapper(getTypeClass());
        Class<?> clsWrapper = Wrappers.getWrapper(cls);

        return clsWrapper.isAssignableFrom(thisWrapper);
    }

    @Override
    public String toString() {
        List<String> args = Arrays.stream(getArgs()).map(GenericType::toString).toList();
        List<String> anns = Arrays.stream(getAnnotations()).map(Annotation::annotationType).map(Class::getTypeName).toList();
        return "GenericType[" +
                "Type: " + getGenericType() +
                ", Class: " + getTypeClass() +
                ", Args (Generics): " + (args.isEmpty() ? "[NONE]" : "{" + String.join(", ", args) + "}") +
                ", Annotations: " + (anns.isEmpty() ? "[NONE]" : "{" + String.join(", ", anns) + "}") +
                "]";
    }

    @Override
    public String toSimpleString() {
        return "GenericType of " + getGenericType().getTypeName();
    }
}

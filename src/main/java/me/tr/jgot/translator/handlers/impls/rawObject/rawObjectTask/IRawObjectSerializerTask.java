package me.tr.jgot.translator.handlers.impls.rawObject.rawObjectTask;

import me.tr.jgot.beans.components.Component;
import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.results.ObjectImmutableResult;
import me.tr.jgot.beans.results.Result;
import me.tr.jgot.serializer.impls.iterative.ISerializer;
import me.tr.jgot.serializer.impls.iterative.ISerializerTask;
import me.tr.jgot.translator.handlers.impls.rawObject.RawObject;
import me.tr.utilities.validators.Preconditions;

import java.util.Deque;

public class IRawObjectSerializerTask<IN, OUT> extends ISerializerTask<IN, OUT> implements RawObjectTask {
    private final RawObject rawObject;

    public IRawObjectSerializerTask(IN object,
                                    GenericType<IN> objectType,
                                    Component component,
                                    GenericType<OUT> outputType,
                                    Result<OUT> result,
                                    ISerializer serializer,
                                    Deque<ISerializerTask<?, ?>> tasks,
                                    RawObject rawObject) {
        super(object, objectType, component, outputType, result, serializer, tasks);
        this.rawObject = Preconditions.parameterNotNull(rawObject, "rawObject");
    }


    public static <IN, OUT> IRawObjectSerializerTask<IN, OUT> newTask(IN object,
                                                                      Component component,
                                                                      GenericType<OUT> outputType,
                                                                      Result<OUT> result,
                                                                      ISerializer serializer,
                                                                      Deque<ISerializerTask<?, ?>> tasks,
                                                                      RawObject rawObject) {
        return new IRawObjectSerializerTask<>(object, GenericType.of(object), component, outputType, result, serializer, tasks, rawObject);
    }

    public static <IN, OUT> IRawObjectSerializerTask<IN, OUT> newTask(IN object,
                                                                      GenericType<OUT> outputType,
                                                                      Result<OUT> result,
                                                                      ISerializer serializer,
                                                                      Deque<ISerializerTask<?, ?>> tasks,
                                                                      RawObject rawObject) {
        return newTask(object, GenericType.of(object), outputType, result, serializer, tasks, rawObject);
    }

    public static <IN> IRawObjectSerializerTask<IN, Object> newTask(IN object, ISerializer serializer,
                                                                    Deque<ISerializerTask<?, ?>> tasks,
                                                                    RawObject rawObject) {
        return newTask(object, GenericType.OBJECT, new ObjectImmutableResult(), serializer, tasks, rawObject);
    }

    public RawObject getRawObject() {
        return rawObject;
    }

}

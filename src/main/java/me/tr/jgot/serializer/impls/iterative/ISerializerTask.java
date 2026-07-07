package me.tr.jgot.serializer.impls.iterative;

import me.tr.jgot.beans.components.Component;
import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.results.ObjectImmutableResult;
import me.tr.jgot.beans.results.Result;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.translator.handlers.impls.rawObject.RawObject;
import me.tr.jgot.translator.handlers.impls.rawObject.rawObjectTask.IRawObjectSerializerTask;
import me.tr.utilities.validators.Preconditions;

import java.util.Deque;

public class ISerializerTask<IN, OUT> extends SerializerTask<IN, OUT> {
    private final Deque<ISerializerTask<?, ?>> tasks;

    public ISerializerTask(IN object,
                           GenericType<IN> objectType,
                           Component component,
                           GenericType<OUT> outputType,
                           Result<OUT> result,
                           ISerializer serializer,
                           Deque<ISerializerTask<?, ?>> tasks) {
        super(object, objectType, component, outputType, result, serializer);
        this.tasks = Preconditions.parameterNotNull(tasks, "tasks");
    }


    public static <IN, OUT> ISerializerTask<IN, OUT> newTask(IN object,
                                                             Component component,
                                                             GenericType<OUT> outputType,
                                                             Result<OUT> result,
                                                             ISerializer serializer,
                                                             Deque<ISerializerTask<?, ?>> tasks) {
        return new ISerializerTask<>(object, GenericType.of(object), component, outputType, result, serializer, tasks);
    }

    public static <IN, OUT> ISerializerTask<IN, OUT> newTask(IN object,
                                                             GenericType<OUT> outputType,
                                                             Result<OUT> result,
                                                             ISerializer serializer,
                                                             Deque<ISerializerTask<?, ?>> tasks) {
        return newTask(object, GenericType.of(object), outputType, result, serializer, tasks);
    }

    public static <IN> ISerializerTask<IN, Object> newTask(IN object, ISerializer serializer,
                                                           Deque<ISerializerTask<?, ?>> tasks) {
        return newTask(object, GenericType.OBJECT, new ObjectImmutableResult(), serializer, tasks);
    }

    public Deque<ISerializerTask<?, ?>> getTasks() {
        return tasks;
    }

    @Override
    public ISerializer getTranslator() {
        return (ISerializer) super.getTranslator();
    }

    public void resolveIterative() {
        getSystems().getResolver().resolve();
    }

    @Override
    public void resolve() {
        getTasks().push(this);
    }

    @Override
    public <N_IN, N_OUT> SerializerTask<N_IN, N_OUT> create(N_IN object, Component component,
                                                            GenericType<N_OUT> outputType,
                                                            Result<N_OUT> result, RawObject rawObject) {
        return IRawObjectSerializerTask.newTask(object, component, outputType, result, getTranslator(), getTasks(), rawObject);
    }

    @Override
    public <N_IN, N_OUT> SerializerTask<N_IN, N_OUT> create(N_IN object, Component component,
                                                            GenericType<N_OUT> outputType, Result<N_OUT> result) {
        return newTask(object, component, outputType, result, getTranslator(), getTasks());
    }

    @Override
    public String toString() {
        return "Iterative SerializerTask[" +
                "Object: " + getObject() +
                ", ObjectType: " + getObjectType() +
                ", Source: " + getSource() +
                ", OutputType: " + getOutputType() +
                ", Result: " + getResult() +
                ", Serializer: " + getTranslator() +
                ", Systems: " + getSystems() +
                ", Options: " + getOptions() +
                ", Tasks: " + tasks.size() +
                ", Scheduled: " + tasks.contains(this) +
                ']';
    }
}

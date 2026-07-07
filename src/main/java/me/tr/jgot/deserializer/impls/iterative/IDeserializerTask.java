package me.tr.jgot.deserializer.impls.iterative;

import me.tr.jgot.beans.components.Component;
import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.results.ImmutableTypedResult;
import me.tr.jgot.beans.results.Result;
import me.tr.jgot.deserializer.DeserializerTask;
import me.tr.jgot.translator.handlers.impls.rawObject.RawObject;
import me.tr.jgot.translator.handlers.impls.rawObject.rawObjectTask.IRawObjectDeserializerTask;
import me.tr.utilities.validators.Preconditions;

import java.util.Deque;

public class IDeserializerTask<IN, OUT> extends DeserializerTask<IN, OUT> {
    protected final Deque<IDeserializerTask<?, ?>> tasks;

    public IDeserializerTask(IN object,
                             GenericType<IN> objectType,
                             Component component,
                             GenericType<OUT> outputType,
                             Result<OUT> result,
                             IDeserializer deserializer,
                             Deque<IDeserializerTask<?, ?>> tasks) {
        super(object, objectType, component, outputType, result, deserializer);
        this.tasks = Preconditions.parameterNotNull(tasks, "tasks");
    }


    public static <IN, OUT> IDeserializerTask<IN, OUT> newTask(IN object,
                                                               Component component,
                                                               GenericType<OUT> outputType,
                                                               Result<OUT> result,
                                                               IDeserializer deserializer,
                                                               Deque<IDeserializerTask<?, ?>> tasks) {
        return new IDeserializerTask<>(object, GenericType.of(object), component, outputType, result, deserializer, tasks);
    }

    public static <IN, OUT> IDeserializerTask<IN, OUT> newTask(IN object,
                                                               GenericType<OUT> outputType,
                                                               Result<OUT> result,
                                                               IDeserializer deserializer,
                                                               Deque<IDeserializerTask<?, ?>> tasks) {
        return newTask(object, GenericType.of(object), outputType, result, deserializer, tasks);
    }

    public static <IN, OUT> IDeserializerTask<IN, OUT> newTask(IN object,
                                                               GenericType<OUT> outputType,
                                                               IDeserializer deserializer,
                                                               Deque<IDeserializerTask<?, ?>> tasks) {
        return newTask(object, GenericType.of(object), outputType, new ImmutableTypedResult<>(), deserializer, tasks);
    }

    public Deque<IDeserializerTask<?, ?>> getTasks() {
        return tasks;
    }

    @Override
    public IDeserializer getTranslator() {
        return (IDeserializer) super.getTranslator();
    }

    public void resolveIterative() {
        getSystems().getResolver().resolve();
    }

    @Override
    public void resolve() {
        getTasks().push(this);
    }

    @Override
    public <N_IN, N_OUT> DeserializerTask<N_IN, N_OUT> create(N_IN object, Component component,
                                                              GenericType<N_OUT> outputType,
                                                              Result<N_OUT> result) {
        return newTask(object, component, outputType, result, getTranslator(), getTasks());
    }

    @Override
    public <N_IN, N_OUT> IRawObjectDeserializerTask<N_IN, N_OUT> create(N_IN object, Component component, GenericType<N_OUT> outputType,
                                                                        Result<N_OUT> result, RawObject rawObject) {
        return IRawObjectDeserializerTask.newTask(object, component, outputType, result, getTranslator(), getTasks(), rawObject);
    }
}

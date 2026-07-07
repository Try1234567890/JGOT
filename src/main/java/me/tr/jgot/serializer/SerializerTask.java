package me.tr.jgot.serializer;

import me.tr.jgot.beans.components.Component;
import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.results.Result;
import me.tr.jgot.translator.TranslatorTask;
import me.tr.jgot.translator.handlers.impls.rawObject.RawObject;
import me.tr.jgot.translator.options.TranslatorTaskOptions;
import me.tr.utilities.validators.Preconditions;

public abstract class SerializerTask<IN, OUT> implements TranslatorTask<IN, OUT> {
    private final IN object;
    private final GenericType<IN> objectType;
    private final Component source;
    private final GenericType<OUT> outputType;
    private final Result<OUT> result;
    private final Serializer serializer;
    private final SerializerTaskSystems<OUT> systems;
    private final TranslatorTaskOptions options;

    public SerializerTask(IN object,
                          GenericType<IN> objectType,
                          Component source,
                          GenericType<OUT> outputType,
                          Result<OUT> result,
                          Serializer serializer) {
        this.object = object;
        this.objectType = Preconditions.parameterNotNull(objectType, "objectType");
        this.source = Preconditions.parameterNotNull(source, "source");
        this.outputType = Preconditions.parameterNotNull(outputType, "outputType");
        Preconditions.parameterNotNull(result, "result");
        this.result = Preconditions.ensure(result.isImmutable(), result, result.toImmutable());
        this.serializer = Preconditions.parameterNotNull(serializer, "serializer");
        this.systems = SerializerTaskSystems.of(this);
        this.options = new TranslatorTaskOptions();
    }

    @Override
    public IN getObject() {
        return object;
    }

    @Override
    public GenericType<IN> getObjectType() {
        return objectType;
    }

    @Override
    public Component getSource() {
        return source;
    }

    @Override
    public GenericType<OUT> getOutputType() {
        return outputType;
    }

    @Override
    public Result<OUT> getResult() {
        return result;
    }

    @Override
    public SerializerTaskSystems<OUT> getSystems() {
        return systems;
    }

    @Override
    public TranslatorTaskOptions getOptions() {
        return options;
    }

    @Override
    public Serializer getTranslator() {
        return serializer;
    }

    @Override
    public Serializer.SerializerOptions getTranslatorOptions() {
        return (Serializer.SerializerOptions) TranslatorTask.super.getTranslatorOptions();
    }

    @Override
    public abstract <N_IN, N_OUT> SerializerTask<N_IN, N_OUT> create(N_IN object, Component component,
                                                                     GenericType<N_OUT> outputType,
                                                                     Result<N_OUT> result, RawObject rawObject);

    @Override
    public abstract <N_IN, N_OUT> SerializerTask<N_IN, N_OUT> create(N_IN object, Component component,
                                                                     GenericType<N_OUT> outputType, Result<N_OUT> result);

    @Override
    public <N_IN, N_OUT> SerializerTask<N_IN, N_OUT> createWithOutput(N_IN object, GenericType<N_OUT> outputType,
                                                                      Result<N_OUT> result) {
        return (SerializerTask<N_IN, N_OUT>) TranslatorTask.super.createWithOutput(object, outputType, result);
    }

    @Override
    public <N_IN, N_OUT> SerializerTask<N_IN, N_OUT> createWithOutputAndNewResult(N_IN object, Component component,
                                                                                  GenericType<N_OUT> outputType) {
        return (SerializerTask<N_IN, N_OUT>) TranslatorTask.super.createWithOutputAndNewResult(object, component, outputType);
    }

    @Override
    public <N_IN> SerializerTask<N_IN, Object> create(N_IN object, Component component, Result<Object> result) {
        return (SerializerTask<N_IN, Object>) TranslatorTask.super.create(object, component, result);
    }

    @Override
    public <N_IN, N_OUT> SerializerTask<N_IN, N_OUT> createWithOutputAndNewResult(N_IN object, GenericType<N_OUT> outputType) {
        return (SerializerTask<N_IN, N_OUT>) TranslatorTask.super.createWithOutputAndNewResult(object, outputType);
    }

    @Override
    public <N_IN> SerializerTask<N_IN, Object> create(N_IN object, Result<Object> result) {
        return (SerializerTask<N_IN, Object>) TranslatorTask.super.create(object, result);
    }

    @Override
    public <N_IN> SerializerTask<N_IN, Object> createWithNewResult(N_IN object, Component component) {
        return (SerializerTask<N_IN, Object>) TranslatorTask.super.createWithNewResult(object, component);
    }

    @Override
    public <N_IN> SerializerTask<N_IN, OUT> createWithSameResult(N_IN object, Component component) {
        return (SerializerTask<N_IN, OUT>) TranslatorTask.super.createWithSameResult(object, component);
    }

    @Override
    public <N_IN> SerializerTask<N_IN, Object> createWithNewResult(N_IN object) {
        return (SerializerTask<N_IN, Object>) TranslatorTask.super.createWithNewResult(object);
    }

    @Override
    public <N_IN> SerializerTask<N_IN, OUT> createWithSameResult(N_IN object) {
        return (SerializerTask<N_IN, OUT>) TranslatorTask.super.createWithSameResult(object);
    }

    @Override
    public SerializerTask<IN, OUT> withNewResult() {
        return (SerializerTask<IN, OUT>) TranslatorTask.super.withNewResult();
    }

    @Override
    public String toString() {
        return "SerializerTask[" +
                "Object: " + object +
                ", ObjectType: " + objectType +
                ", Source: " + source +
                ", OutputType: " + outputType +
                ", Result: " + result +
                ", Serializer: " + serializer +
                ", Systems: " + systems +
                ", Options: " + options + ']';
    }
}

































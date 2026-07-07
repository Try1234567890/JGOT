package me.tr.jgot.deserializer;

import me.tr.jgot.beans.components.Component;
import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.results.Result;
import me.tr.jgot.translator.TranslatorTask;
import me.tr.jgot.translator.handlers.impls.rawObject.RawObject;
import me.tr.jgot.translator.options.TranslatorTaskOptions;
import me.tr.utilities.validators.Preconditions;

import java.util.Map;

public abstract class DeserializerTask<IN, OUT> implements TranslatorTask<IN, OUT> {
    private final IN object;
    private final GenericType<IN> objectType;
    private final Component source;
    private final GenericType<OUT> outputType;
    private final Result<OUT> result;
    private final Deserializer deserializer;
    private final DeserializerTaskSystems<OUT> systems;
    private final TranslatorTaskOptions options;

    public DeserializerTask(IN object,
                            GenericType<IN> objectType,
                            Component source,
                            GenericType<OUT> outputType,
                            Result<OUT> result,
                            Deserializer deserializer) {
        this.object = object;
        this.objectType = Preconditions.parameterNotNull(objectType, "objectType");
        this.source = Preconditions.parameterNotNull(source, "source");
        this.outputType = Preconditions.parameterNotNull(outputType, "outputType");
        Preconditions.parameterNotNull(result, "result");
        this.result = Preconditions.ensure(result.isImmutable(), result, result.toImmutable());
        this.deserializer = Preconditions.parameterNotNull(deserializer, "deserializer");
        this.systems = DeserializerTaskSystems.of(this);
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
    public DeserializerTaskSystems<OUT> getSystems() {
        return systems;
    }

    @Override
    public TranslatorTaskOptions getOptions() {
        return options;
    }

    @Override
    public Deserializer getTranslator() {
        return deserializer;
    }

    public OUT newInstance(Map<String, Object> parameters) {
        return getSystems().getInstancer().newInstance(getOutputType().getTypeClass(), parameters);
    }

    @Override
    public abstract <N_IN, N_OUT> DeserializerTask<N_IN, N_OUT> create(N_IN object, Component component,
                                                                       GenericType<N_OUT> outputType, Result<N_OUT> result);

    @Override
    public abstract <N_IN, N_OUT> DeserializerTask<N_IN, N_OUT> create(N_IN object, Component component,
                                                                       GenericType<N_OUT> outputType, Result<N_OUT> result,
                                                                       RawObject rawObject);

    @Override
    public String toString() {
        return "SerializerTask[" +
                "Object: " + object +
                ", ObjectType: " + objectType +
                ", Source: " + source +
                ", OutputType: " + outputType +
                ", Result: " + result +
                ", Deserializer: " + deserializer +
                ", Systems: " + systems +
                ", Options: " + options + ']';
    }
}

































package me.tr.jgot.instancer;

import me.tr.jgot.beans.components.executable.parameters.ArgumentsContainer;
import me.tr.jgot.beans.components.executable.parameters.ExecutableArguments;
import me.tr.jgot.beans.results.ImmutableResult;
import me.tr.jgot.beans.results.ImmutableTypedResult;
import me.tr.jgot.deserializer.Deserializer;
import me.tr.jgot.deserializer.impls.iterative.IDeserializer;
import me.tr.jgot.exceptions.IncompleteTaskException;
import me.tr.utilities.validators.Preconditions;

import java.util.HashMap;
import java.util.Map;

public class InstancerTask<T> {
    private final Class<T> toInstance;
    private final Deserializer deserializer;
    private final ExecutableArguments arguments;
    private final ImmutableResult<T> result;

    public InstancerTask(Class<T> toInstance,
                         Deserializer deserializer,
                         Map<String, Object> rawArguments) {
        this.toInstance = Preconditions.parameterNotNull(toInstance, "toInstance");
        this.deserializer = Preconditions.parameterNotNull(deserializer, "deserializer");
        this.arguments = new ExecutableArguments(new ArgumentsContainer(
                Preconditions.simpleNotNull(rawArguments, new HashMap<>())), getDeserializer());
        this.result = new ImmutableTypedResult<>();
    }

    public static <T> InstancerTask<T> iterative(Class<T> toInstance, Map<String, Object> rawArguments) {
        return new InstancerTask<>(toInstance, new IDeserializer(), rawArguments);
    }

    public Class<T> getToInstance() {
        return toInstance;
    }

    public Deserializer getDeserializer() {
        return deserializer;
    }

    public ExecutableArguments getArguments() {
        return arguments;
    }

    public ArgumentsContainer getRawArguments() {
        return arguments.getRawArguments();
    }

    public ImmutableResult<T> getResult() {
        return result;
    }

    public T getResultReference() {
        if (!getResult().hasResult()) {
            throw new IncompleteTaskException("The instancer task of " + toInstance + ": " + this + " is not completed yet.");
        }
        return result.getReference();
    }

    public void complete(T result) {
        getResult().accept(result);
    }

    public boolean hasRawArguments() {
        return arguments != null && !arguments.isEmpty();
    }

    @Override
    public String toString() {
        return "InstancerTask[" +
                "ToInstance: " + toInstance +
                ", Deserializer: " + deserializer +
                ", Arguments: " + arguments +
                ", Result: " + result + ']';

    }
}

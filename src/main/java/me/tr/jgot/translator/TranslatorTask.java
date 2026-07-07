package me.tr.jgot.translator;

import me.tr.jgot.beans.components.Component;
import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.components.type.GenericTypeArgument;
import me.tr.jgot.beans.results.ImmutableTypedResult;
import me.tr.jgot.beans.results.Result;
import me.tr.jgot.exceptions.IncompleteTaskException;
import me.tr.jgot.exceptions.VerificationTaskException;
import me.tr.jgot.translator.handlers.impls.rawObject.RawObject;
import me.tr.jgot.translator.options.TranslatorOptions;
import me.tr.jgot.translator.options.TranslatorTaskOptions;
import me.tr.jgot.translator.systems.TranslatorTaskSystems;
import me.tr.jgot.translator.systems.resolver.TranslatorTaskResolver;
import me.tr.jgot.utility.Logger;

import java.util.Optional;

public interface TranslatorTask<IN, OUT> {

    /**
     * Retrieve the translator that has created this task.
     *
     * @return the translator that has created this task.
     */
    Translator getTranslator();

    default TranslatorOptions getTranslatorOptions() {
        return getTranslator().getOptions();
    }

    TranslatorTaskOptions getOptions();

    /**
     * Retrieves the object that this task is processing.
     *
     * @return the object undergoing processing.
     */
    IN getObject();

    /**
     * Retrieves the generic type of the processing object.
     *
     * @return the {@link GenericType} of {@link #getObject()}.
     */
    GenericType<IN> getObjectType();

    /**
     * Retrieves the component where the object originated from.
     * <p>
     * If this task does not originate from a component (e.g. if it is the root task),
     * this method returns the same value as {@link #getObjectType()}.
     *
     * @return the source component of the object.
     */
    Component getSource();

    /**
     * Retrieves the expected output type of this task.
     *
     * @return the expected {@link GenericType} of the output.
     */
    GenericType<OUT> getOutputType();


    default Optional<GenericTypeArgument<?>> getOutputArgumentAt(int index) {
        return getOutputType().getArgumentAt(index);
    }

    default GenericTypeArgument<?> getOutputArgumentAtOrDefault(int index, Class<?> cls) {
        return getOutputType().getArgumentAtOrDefault(index, cls);
    }

    /**
     * Retrieves the result container of this task.
     *
     * @return the {@link Result} instance associated with this task.
     */
    Result<OUT> getResult();

    /**
     * Retrieve the result reference if available, or {@code null} if task is not completed.
     *
     * @return the result reference.
     */
    default OUT getResultReference() {
        if (!ensureIsComplete()) {
            throw new IncompleteTaskException("Task is not complete.");
        }
        return getResult().getReference();
    }

    /**
     * Verifies the result using the task's internal verifier system and returns it if successful.
     *
     * @param <T>  The expected type of the verified result.
     * @param type The expected result type token.
     * @return the verified result object.
     * @throws VerificationTaskException if the result verification fails.
     * @throws IncompleteTaskException   if the task has not been completed yet.
     */
    default <T> T verifyAndGetResult(GenericType<T> type) throws VerificationTaskException {
        return getSystems().getVerifier().verify(type);
    }

    /**
     * Checks whether the task is complete (i.e., a result has been accepted).
     *
     * @return {@code true} if the task is complete, otherwise {@code false}.
     */
    default boolean isComplete() {
        return getResult().hasResult();
    }

    /**
     * Completes the task by accepting the provided {@code result}.
     * <p>
     * This is a shortcut for {@code getResult().accept(result)}.
     *
     * @param result the final output of this task.
     * @see Result#accept(Object)
     */
    default void complete(OUT result) {
        getResult().accept(result);
    }

    /**
     * Retrieves the subsystems manager associated with this task.
     *
     * @return the {@link TranslatorTaskSystems} instance for this task.
     */
    TranslatorTaskSystems<OUT> getSystems();

    /**
     * Resolves this task using the internal resolver system.
     * <p>
     * This is a shortcut for {@code getSystems().getResolver().resolve()}.
     *
     * @see TranslatorTaskResolver#resolve()
     */
    default void resolve() {
        getSystems().getResolver().resolve();
    }


    <N_IN, N_OUT> TranslatorTask<N_IN, N_OUT> create(N_IN object,
                                                     Component component,
                                                     GenericType<N_OUT> outputType,
                                                     Result<N_OUT> result,
                                                     RawObject rawObject);

    <N_IN, N_OUT> TranslatorTask<N_IN, N_OUT> create(N_IN object,
                                                     Component component,
                                                     GenericType<N_OUT> outputType,
                                                     Result<N_OUT> result);

    default <N_IN, N_OUT> TranslatorTask<N_IN, N_OUT> createWithOutput(N_IN object,
                                                                       GenericType<N_OUT> outputType,
                                                                       Result<N_OUT> result) {
        return create(object, getSource(), outputType, result);
    }

    default <N_IN, N_OUT> TranslatorTask<N_IN, N_OUT> createWithOutputAndNewResult(N_IN object,
                                                                                   Component component,
                                                                                   GenericType<N_OUT> outputType) {
        return create(object, component, outputType, new ImmutableTypedResult<>());
    }

    default <N_IN> TranslatorTask<N_IN, Object> create(N_IN object,
                                                       Component component,
                                                       Result<Object> result) {
        return create(object, component, GenericType.OBJECT, result);
    }

    default <N_IN, N_OUT> TranslatorTask<N_IN, N_OUT> createWithOutputAndNewResult(N_IN object,
                                                                                   GenericType<N_OUT> outputType) {
        return create(object, getSource(), outputType, new ImmutableTypedResult<>());
    }

    default <N_IN> TranslatorTask<N_IN, Object> create(N_IN object,
                                                       Result<Object> result) {
        return create(object, getSource(), GenericType.OBJECT, result);
    }

    default <N_IN> TranslatorTask<N_IN, Object> createWithNewResult(N_IN object,
                                                                    Component component) {
        return createWithOutputAndNewResult(object, component, GenericType.OBJECT);
    }

    default <N_IN> TranslatorTask<N_IN, OUT> createWithSameResult(N_IN object,
                                                                  Component component) {
        return create(object, component, getOutputType(), getResult());
    }

    default <N_IN> TranslatorTask<N_IN, Object> createWithNewResult(N_IN object) {
        return createWithOutputAndNewResult(object, getSource(), GenericType.OBJECT);
    }

    default <N_IN> TranslatorTask<N_IN, OUT> createWithSameResult(N_IN object) {
        return createWithSameResult(object, getSource());
    }

    /**
     * Duplicates this task with its current object and component, but with a fresh, empty result.
     *
     * @return a new task instance identical to this one but containing no result.
     */
    default TranslatorTask<IN, OUT> withNewResult() {
        return create(getObject(), getSource(), getOutputType(), new ImmutableTypedResult<>());
    }


    default <N_IN, N_OUT> void translate(N_IN object,
                                         Component component,
                                         GenericType<N_OUT> outputType,
                                         Result<N_OUT> result,
                                         RawObject rawObject) {
        create(object, component, outputType, result, rawObject).resolve();
    }


    default <N_IN, N_OUT> void translate(N_IN object,
                                         Component component,
                                         GenericType<N_OUT> outputType,
                                         Result<N_OUT> result) {
        create(object, component, outputType, result).resolve();
    }

    default <N_IN, N_OUT> void translateWithOutput(N_IN object,
                                                   GenericType<N_OUT> outputType,
                                                   Result<N_OUT> result) {
        create(object, getSource(), outputType, result).resolve();
    }

    default <N_IN, N_OUT> void translateWithOutputAndNewResult(N_IN object,
                                                               Component component,
                                                               GenericType<N_OUT> outputType) {
        create(object, component, outputType, new ImmutableTypedResult<>()).resolve();
    }

    default <N_IN> void translate(N_IN object,
                                  Component component,
                                  Result<Object> result) {
        create(object, component, GenericType.OBJECT, result).resolve();
    }

    default <N_IN, N_OUT> void translateWithOutputAndNewResult(N_IN object,
                                                               GenericType<N_OUT> outputType) {
        create(object, getSource(), outputType, new ImmutableTypedResult<>()).resolve();
    }

    default <N_IN> void translate(N_IN object,
                                  Result<Object> result) {
        create(object, getSource(), GenericType.OBJECT, result).resolve();
    }

    default <N_IN> void translateWithNewResult(N_IN object,
                                               Component component) {
        createWithOutputAndNewResult(object, component, GenericType.OBJECT).resolve();
    }

    default <N_IN> void translateWithNewResult(N_IN object) {
        createWithOutputAndNewResult(object, getSource(), GenericType.OBJECT).resolve();
    }

    default <N_IN> void translateWithSameResult(N_IN object,
                                                Component component) {
        create(object, component, getOutputType(), getResult()).resolve();
    }


    default <N_IN> void translateWithSameResult(N_IN object) {
        createWithSameResult(object, getSource()).resolve();
    }

    /**
     * Ensures that this task is complete, throwing an exception if it is not and must be completed.
     *
     * @return {@code false} if is not complete and can be not completed, {@code true} otherwise.
     * @throws IncompleteTaskException if the task is not yet complete and must be completed.
     */
    default boolean ensureIsComplete() throws IncompleteTaskException {
        if (!isComplete()) {
            if (getOptions().IGNORE_IF_NOT_COMPLETED.get()) {
                Logger.debug("Task " + this + " can be not completed due to \"IGNORE_IF_NOT_COMPLETED\" option.");
                return false;
            }

            throw new IncompleteTaskException("The resolve process output of task " + this + " is not complete! " +
                    "Make sure there is an handler that can manage the translation of " + getObject() +
                    " (type: " + getObjectType() + ").");
        }
        return true;
    }
}
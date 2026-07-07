package me.tr.jgot.translator.systems;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.exceptions.VerificationTaskException;
import me.tr.jgot.translator.TranslatorTask;
import me.tr.utilities.validators.Preconditions;
import org.jetbrains.annotations.NotNull;

public record TranslatorTaskResultVerifier(TranslatorTask<?, ?> task) {

    public TranslatorTaskResultVerifier(TranslatorTask<?, ?> task) {
        this.task = Preconditions.parameterNotNull(task, "task");
    }

    @SuppressWarnings("unchecked")
    public <T> T verify(GenericType<T> type) throws VerificationTaskException {
        Preconditions.parameterNotNull(type, "type");
        task().ensureIsComplete();

        Object result = task.getResult().getReference();

        if (result == null) {
            // If result is null means that
            // the NullValuesHandler accepted it.
            return null;
        }

        Class<?> resultClass = result.getClass();

        if (!type.isAssignableFrom(resultClass)) {
            throw new VerificationTaskException("The task " + task + " verification failed. " +
                    "The expected type " + type + " is not assignable from the task result type " + resultClass.getTypeName());
        }

        return (T) result;
    }

    @Override
    public @NotNull String toString() {
        return "TranslatorTaskResultVerifier{}";
    }
}











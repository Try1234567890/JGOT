package me.tr.jgot.translator.systems.resolver;

import me.tr.jgot.translator.TranslatorTask;
import me.tr.jgot.translator.handlers.phases.TranslatorHandlerPhase;
import me.tr.utilities.validators.Preconditions;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

@SuppressWarnings("ClassCanBeRecord") // cannot
public class TranslatorTaskResolver {
    private final TranslatorTask<Object, Object> task;
    private final TranslatorHandlerPhase.PhaseCreator[] phases;

    @SuppressWarnings("unchecked")
    public TranslatorTaskResolver(TranslatorTask<?, ?> task,
                                  TranslatorHandlerPhase.PhaseCreator... phases) {
        this.task = Preconditions.parameterNotNull((TranslatorTask<Object, Object>) task, "task");
        this.phases = Preconditions.parameterNotNull(phases, "phases");
        Preconditions.check(phases.length > 0,
                "There isn't enough phases to run TranslatorTaskResolver. Phases amount: " + phases.length);
    }

    public TranslatorTask<Object, Object> getTask() {
        return task;
    }

    public TranslatorHandlerPhase.PhaseCreator[] getPhases() {
        return phases;
    }

    public int getPhasesAmount() {
        return phases.length;
    }

    public void resolve() {
        TranslatorTask<Object, Object> task = getTask().withNewResult();

        for (int i = 0; i < getPhasesAmount(); i++) {
            TranslatorHandlerPhase.PhaseCreator phaseCreator = getPhases()[i];
            TranslatorHandlerPhase phase = phaseCreator.create(task);
            Optional<TranslatorTask<Object, Object>> phaseResult = phase.getExecutor().execute();

            if (phaseResult.isEmpty()) {
                // No handlers ran, skip the 'task' assignation.
                continue;
            }

            // This is already a fresh task.
            task = phaseResult.get();
        }

        // The result is the 'task' object due to 'createNextTask'
        // method call at the end of the for each loop.
        Object result = task.getObject();
        getTask().complete(result);
    }

    @Override
    public @NotNull String toString() {
        return "Resolver with " + getPhasesAmount() + " phases";
    }
}














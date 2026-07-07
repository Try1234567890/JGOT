package me.tr.jgot.translator.systems.resolver;

import me.tr.jgot.translator.TranslatorTask;
import me.tr.jgot.translator.handlers.TranslatorHandler;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.phases.TranslatorHandlerPhase;
import me.tr.jgot.utility.Logger;
import me.tr.utilities.validators.Preconditions;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public record TranslatorHandlerPhaseExecutor(TranslatorHandlerPhase phase) {

    public TranslatorHandlerPhaseExecutor(TranslatorHandlerPhase phase) {
        this.phase = Preconditions.parameterNotNull(phase, "phase");
    }

    public Optional<TranslatorTask<Object, Object>> execute() {
        return executePhase(phase());
    }

    private static Optional<TranslatorTask<Object, Object>> executePhase(TranslatorHandlerPhase phase) {
        List<TranslatorHandlerFacade<Object, Object>> facades = new ArrayList<>(phase.getPhaseHandlers());

        if (facades.isEmpty()) {
            Logger.debug("There is no handlers to execute for " + phase);
            return Optional.empty();
        }

        // This is already a fresh task created by the
        // task resolver, we mustn't create a new one here!
        TranslatorTask<Object, Object> currentTask = phase.getTask();

        while (!facades.isEmpty()) {
            TranslatorHandler<Object, Object> handler = facades.removeFirst().newHandler(currentTask);
            handler.handle();

            currentTask = createNextTask(currentTask);
        }

        // Execute sub-phases
        // -------------------------------------------------------------------------
        // The 'currentTask' parameter cannot be null here because:
        // The task provided to an handler cannot be null and here we executed
        // at least one handler, because if there aren't handlers for this phase,
        // the execution of this method stops at the start.
        // The 'currentTask' is already a fresh task (or, in other words, with non-completed result).
        Optional<TranslatorTask<Object, Object>> subPhaseResult = executeSubPhases(phase, currentTask);

        if (subPhaseResult.isPresent()) {
            // Some sub-phases are present, if some has run than a new value is
            // assigned to 'currentTask', otherwise the same task is re-assigned.
            // For now, I prefer to maintain the re-assignation of the same value, maybe in
            // future we can decide to add a check for do not re-assign the same task.

            // Update the final task ran with the subphase result (that is a fresh task).
            currentTask = subPhaseResult.get();
        }

        return Optional.of(currentTask);
    }

    private static Optional<TranslatorTask<Object, Object>> executeSubPhases(TranslatorHandlerPhase phase,
                                                                             TranslatorTask<Object, Object> task) {
        Set<TranslatorHandlerPhase.PhaseCreator> subPhasesCreator = phase.getSubPhases();

        if (subPhasesCreator.isEmpty()) {
            Logger.debug("There is not sub phase to execute for " + phase);
            return Optional.empty();
        }

        // This is already a fresh task (or with non-completed result)
        // provided by the 'executePhase' method.
        TranslatorTask<Object, Object> currentTask = task;

        for (int i = 0; i < subPhasesCreator.size(); i++) {
            TranslatorHandlerPhase.PhaseCreator subPhaseCreator = subPhasesCreator.iterator().next();
            TranslatorHandlerPhase subPhase = subPhaseCreator.create(currentTask);
            Optional<? extends TranslatorTask<Object, Object>> phaseResult = executePhase(subPhase);

            if (phaseResult.isEmpty()) {
                // No handlers had run.
                continue;
            }

            currentTask = createNextTask(phaseResult.get());
        }

        return Optional.of(currentTask);
    }

    private static TranslatorTask<Object, Object> createNextTask(TranslatorTask<Object, Object> currentTask) {
        if (!currentTask.ensureIsComplete()) {
            return currentTask;
        } else {
            Object result = currentTask.getResultReference();
            return currentTask.createWithNewResult(result);
        }
    }

    // We don't override the toString() method.
}






















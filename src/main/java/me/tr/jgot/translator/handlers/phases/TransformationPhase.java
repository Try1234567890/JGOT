package me.tr.jgot.translator.handlers.phases;

import me.tr.jgot.exceptions.AmbiguousHandlerException;
import me.tr.jgot.translator.TranslatorTask;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlersRegistry;
import me.tr.jgot.translator.handlers.scopes.Scope;
import me.tr.jgot.utility.Logger;

import java.util.Set;

public class TransformationPhase extends TranslatorHandlerPhase {

    public TransformationPhase(TranslatorTask<Object, Object> task,
                               TranslatorHandlersRegistry registry) {
        super(task, registry);
        int handlerAmt = getPhaseHandlersAmount();
        if (handlerAmt > 1) {
            Logger.debug("More than 1 transformation handler has found for " + task +
                    ". Try to choosing the handler with highest priority...");
            resolveHighestPriorityHandler();
        }
    }

    @Override
    public Set<PhaseCreator> getSubPhases() {
        return Set.of(
                (task) -> new RefinementPhase(task, getRegistry())
        );
    }

    @Override
    public Scope getScope() {
        return Scope.TRANSFORMATION;
    }

    /**
     * Resolve the handler with the highest priority among all registered handlers for this phase
     * and remove all the others.
     * <p>
     * If the handlers amount is <= 1 there is no need to resolve the handler.
     * Otherwise, if the first handler priority is minor or equals than the second one
     * an {@link AmbiguousHandlerException} is thrown.
     *
     * @throws AmbiguousHandlerException if more than one handler with same priority is found.
     */
    private void resolveHighestPriorityHandler() throws AmbiguousHandlerException {
        if (getPhaseHandlersAmount() <= 1) return;

        TranslatorHandlerFacade<Object, Object> highest = getPhaseHandlers().remove();
        while (!getPhaseHandlers().isEmpty()) {
            TranslatorHandlerFacade<Object, Object> current = getPhaseHandlers().remove();
            if (current.priority() > highest.priority()) {
                Logger.debug("The current handler with highest priority " + highest.name() + " has been replaced by " + current.name());
                highest = current;
            } else if (current.priority() == highest.priority()) {
                throw new AmbiguousHandlerException(
                        "The handlers " + highest.name() + " and " + current.name() +
                                " have the same priority (" + highest.priority() + ")." +
                                " Cannot decretate which handler we should use for " + getTask());
            }
        }

        getPhaseHandlers().add(highest);
    }
}























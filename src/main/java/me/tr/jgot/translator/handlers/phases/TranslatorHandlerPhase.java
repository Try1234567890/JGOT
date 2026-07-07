package me.tr.jgot.translator.handlers.phases;

import me.tr.jgot.translator.TranslatorTask;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlersRegistry;
import me.tr.jgot.translator.handlers.scopes.Scoped;
import me.tr.jgot.translator.systems.resolver.TranslatorHandlerPhaseExecutor;
import me.tr.jgot.translator.systems.resolver.TranslatorHandlersChooser;
import me.tr.utilities.validators.Preconditions;

import java.util.Queue;
import java.util.Set;

public abstract class TranslatorHandlerPhase implements Scoped {
    private final TranslatorTask<Object, Object> task;
    private final TranslatorHandlersRegistry registry;
    private final TranslatorHandlersChooser chooser;
    private final TranslatorHandlerPhaseExecutor executor;
    private final Queue<TranslatorHandlerFacade<Object, Object>> handlers;


    public TranslatorHandlerPhase(TranslatorTask<Object, Object> task,
                                  TranslatorHandlersRegistry registry) {
        this.task = Preconditions.parameterNotNull(task, "task");
        this.registry = Preconditions.parameterNotNull(registry, "registry");

        this.chooser = TranslatorHandlersChooser.ofPhase(this);
        this.executor = new TranslatorHandlerPhaseExecutor(this);
        this.handlers = getChooser().choose();
    }

    public TranslatorTask<Object, Object> getTask() {
        return task;
    }

    public TranslatorHandlersRegistry getRegistry() {
        return registry;
    }

    public TranslatorHandlersChooser getChooser() {
        return chooser;
    }

    public TranslatorHandlerPhaseExecutor getExecutor() {
        return executor;
    }

    public Queue<TranslatorHandlerFacade<Object, Object>> getPhaseHandlers() {
        return handlers;
    }

    public int getPhaseHandlersAmount() {
        return getPhaseHandlers().size();
    }

    public Set<PhaseCreator> getSubPhases() {
        // By default there isn't sub-phases.
        return Set.of();
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " with " + getPhaseHandlersAmount() + " handlers";
    }

    public interface PhaseCreator {

        /**
         * Create a new sub-phase.
         *
         * @param task The final task of the previous phase.
         * @return A new instance of {@link TranslatorHandlerPhase}.
         */
        TranslatorHandlerPhase create(TranslatorTask<Object, Object> task);

    }
}














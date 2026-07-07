package me.tr.jgot.translator.systems.resolver;

import me.tr.jgot.translator.TranslatorTask;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlersRegistry;
import me.tr.jgot.translator.handlers.phases.TranslatorHandlerPhase;
import me.tr.jgot.translator.handlers.scopes.Scope;
import me.tr.jgot.utility.Logger;
import me.tr.jgot.utility.priority.Prioritized;
import me.tr.utilities.validators.Preconditions;
import org.jetbrains.annotations.NotNull;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class TranslatorHandlersChooser {
    private final TranslatorTask<Object, Object> task;
    private final Scope scope;
    private final TranslatorHandlersRegistry registry;
    private Queue<TranslatorHandlerFacade<Object, Object>> handlers;

    public TranslatorHandlersChooser(TranslatorTask<Object, Object> task,
                                     Scope scope,
                                     TranslatorHandlersRegistry registry) {
        this.task = Preconditions.parameterNotNull(task, "task");
        this.scope = Preconditions.parameterNotNull(scope, "scope");
        this.registry = Preconditions.parameterNotNull(registry, "registry");
    }

    public static TranslatorHandlersChooser ofPhase(TranslatorHandlerPhase phase) {
        return new TranslatorHandlersChooser(phase.getTask(), phase.getScope(), phase.getRegistry());
    }

    public TranslatorTask<Object, Object> getTask() {
        return task;
    }

    public Scope getScope() {
        return scope;
    }

    public TranslatorHandlersRegistry getRegistry() {
        return registry;
    }

    public Queue<TranslatorHandlerFacade<Object, Object>> choose() {
        if (handlers == null) {
            this.handlers = getHandlers(Prioritized.comparatorDescending());
            return handlers;
        }
        return handlers;
    }

    private Queue<TranslatorHandlerFacade<Object, Object>> getHandlers(Comparator<? super TranslatorHandlerFacade<?, ?>> comparator) {
        final Queue<TranslatorHandlerFacade<Object, Object>> handlers = new PriorityQueue<>(comparator);

        for (TranslatorHandlerFacade<Object, Object> facade : getRegistry().getHandlerFor(getTask())) {
            if (facade.getScope() != getScope()) {
                Logger.debug("The scope of " + facade.name() + " is not " + getScope() + " but " + facade.getScope());
                continue;
            }

            if (!facade.canHandle(getTask())) {
                Logger.debug(facade.name() + " accept as input the task but it cannot handle it.");
                continue;
            }

            handlers.add(facade);
        }

        return handlers;
    }

    @Override
    public @NotNull String toString() {
        return "Handlers chooser with scope " + scope + " from registry " + registry.toString();
    }
}
























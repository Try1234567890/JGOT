package me.tr.jgot.translator.handlers.phases;

import me.tr.jgot.translator.TranslatorTask;
import me.tr.jgot.translator.handlers.TranslatorHandlersRegistry;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.Set;

public class MutationPhase extends TranslatorHandlerPhase {

    public MutationPhase(TranslatorTask<Object, Object> task,
                         TranslatorHandlersRegistry registry) {
        super(task, registry);
    }

    @Override
    public Set<PhaseCreator> getSubPhases() {
        return Set.of(
                (task) -> new RefinementPhase(task, getRegistry())
        );
    }

    @Override
    public Scope getScope() {
        return Scope.MUTATION;
    }
}

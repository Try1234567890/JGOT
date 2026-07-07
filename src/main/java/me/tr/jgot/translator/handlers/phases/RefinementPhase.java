package me.tr.jgot.translator.handlers.phases;

import me.tr.jgot.translator.TranslatorTask;
import me.tr.jgot.translator.handlers.TranslatorHandlersRegistry;
import me.tr.jgot.translator.handlers.scopes.Scope;

public class RefinementPhase extends TranslatorHandlerPhase {

    public RefinementPhase(TranslatorTask<Object, Object> task,
                           TranslatorHandlersRegistry registry) {
        super(task, registry);
    }

    @Override
    public Scope getScope() {
        return Scope.REFINEMENT;
    }
}

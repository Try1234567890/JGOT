package me.tr.jgot.deserializer;

import me.tr.jgot.deserializer.handlers.DeserializerHandlersRegistry;
import me.tr.jgot.instancer.impls.DeserializerTaskInstancer;
import me.tr.jgot.translator.handlers.phases.MutationPhase;
import me.tr.jgot.translator.handlers.phases.RefinementPhase;
import me.tr.jgot.translator.handlers.phases.TransformationPhase;
import me.tr.jgot.translator.handlers.phases.TranslatorHandlerPhase;
import me.tr.jgot.translator.systems.TranslatorTaskResultVerifier;
import me.tr.jgot.translator.systems.TranslatorTaskSystems;
import me.tr.jgot.translator.systems.resolver.TranslatorTaskResolver;

public class DeserializerTaskSystems<OUT> extends TranslatorTaskSystems<OUT> {
    public static final TranslatorHandlerPhase.PhaseCreator[] DEFAULT_PHASES = new TranslatorHandlerPhase.PhaseCreator[]{
            (f) -> new MutationPhase(f, DeserializerHandlersRegistry.getInstance()),
            (f) -> new TransformationPhase(f, DeserializerHandlersRegistry.getInstance()),
            (f) -> new RefinementPhase(f, DeserializerHandlersRegistry.getInstance())
    };

    public DeserializerTaskSystems(TranslatorTaskResolver resolver,
                                   TranslatorTaskResultVerifier verifier,
                                   DeserializerTaskInstancer<OUT> instancer) {
        super(resolver, verifier, instancer);
    }

    public static <OUT> DeserializerTaskSystems<OUT> of(DeserializerTask<?, OUT> task) {
        return new DeserializerTaskSystems<>(new TranslatorTaskResolver(task, DEFAULT_PHASES),
                new TranslatorTaskResultVerifier(task), new DeserializerTaskInstancer<>(task));
    }

    public DeserializerTaskInstancer<OUT> getInstancer() {
        return (DeserializerTaskInstancer<OUT>) super.getInstancer();
    }
}

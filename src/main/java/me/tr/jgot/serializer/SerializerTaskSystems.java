package me.tr.jgot.serializer;

import me.tr.jgot.instancer.impls.GenericInstancer;
import me.tr.jgot.serializer.handlers.SerializerHandlersRegistry;
import me.tr.jgot.translator.handlers.phases.MutationPhase;
import me.tr.jgot.translator.handlers.phases.RefinementPhase;
import me.tr.jgot.translator.handlers.phases.TransformationPhase;
import me.tr.jgot.translator.handlers.phases.TranslatorHandlerPhase;
import me.tr.jgot.translator.systems.TranslatorTaskResultVerifier;
import me.tr.jgot.translator.systems.TranslatorTaskSystems;
import me.tr.jgot.translator.systems.resolver.TranslatorTaskResolver;

public class SerializerTaskSystems<OUT> extends TranslatorTaskSystems<OUT> {
    public static final TranslatorHandlerPhase.PhaseCreator[] DEFAULT_PHASES = new TranslatorHandlerPhase.PhaseCreator[]{
            (f) -> new RefinementPhase(f, SerializerHandlersRegistry.getInstance()),
            (f) -> new TransformationPhase(f, SerializerHandlersRegistry.getInstance()),
            (f) -> new MutationPhase(f, SerializerHandlersRegistry.getInstance())
    };

    public SerializerTaskSystems(TranslatorTaskResolver resolver,
                                 TranslatorTaskResultVerifier verifier,
                                 GenericInstancer<OUT> instancer) {
        super(resolver, verifier, instancer);
    }

    public static <OUT> SerializerTaskSystems<OUT> of(SerializerTask<?, OUT> task) {
        return new SerializerTaskSystems<>(new TranslatorTaskResolver(task, DEFAULT_PHASES),
                new TranslatorTaskResultVerifier(task), new GenericInstancer<>());
    }
}

package me.tr.jgot.translator.systems;

import me.tr.jgot.instancer.impls.GenericInstancer;
import me.tr.jgot.translator.systems.resolver.TranslatorTaskResolver;
import me.tr.utilities.validators.Preconditions;

public class TranslatorTaskSystems<OUT> {
    private final TranslatorTaskResolver resolver;
    private final TranslatorTaskResultVerifier verifier;
    private final GenericInstancer<OUT> instancer;

    public TranslatorTaskSystems(TranslatorTaskResolver resolver,
                                 TranslatorTaskResultVerifier verifier,
                                 GenericInstancer<OUT> instancer) {
        this.resolver = Preconditions.parameterNotNull(resolver, "resolver");
        this.verifier = Preconditions.parameterNotNull(verifier, "verifier");
        this.instancer = Preconditions.parameterNotNull(instancer, "instancer");
    }

    public TranslatorTaskResolver getResolver() {
        return resolver;
    }

    public TranslatorTaskResultVerifier getVerifier() {
        return verifier;
    }

    public GenericInstancer<OUT> getInstancer() {
        return instancer;
    }

    @Override
    public String toString() {
        return "TranslatorTaskSystems[Resolver=" + resolver + ", Verifier=" + verifier + ", Instancer=" + instancer + ']';
    }
}

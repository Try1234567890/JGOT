package me.tr.jgot.translator.handlers.impls.savable;

import me.tr.jgot.annotations.filters.Essential;
import me.tr.jgot.beans.components.AnnotatedComponent;
import me.tr.jgot.exceptions.TranslationException;
import me.tr.jgot.translator.TranslatorTask;
import me.tr.jgot.translator.handlers.TranslatorHandler;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;
import me.tr.utilities.validators.Preconditions;

public class NullValuesHandler extends TranslatorHandler<Object, Object> {

    private NullValuesHandler(TranslatorTask<Object, Object> task) {
        super(task);
    }

    @Override
    public void handle() {
        Preconditions.check(isEssentialValue(), new TranslationException("The value of " + getTask() + " is null but it component is annotated with @Essential."));
        Preconditions.check(taskOptionsAllowNulls(), new TranslationException("The value of " + getTask() + " is null but task doesn't allow null-values."));

        getTask().complete(null);
    }

    private boolean taskOptionsAllowNulls() {
        return getTask().getTranslatorOptions().ALLOW_NULL_VALUES.get();
    }

    private boolean isEssentialValue() {
        AnnotatedComponent.AnnotationPosition pos = getTask().getSource().isAnnotationAssignable(Essential.class);
        return pos != AnnotatedComponent.AnnotationPosition.TYPE;
    }

    @Override
    public TranslatorHandlerFacade<Object, Object> getFacade() {
        return NullValuesHandlerFacade.getInstance();
    }

    public static class NullValuesHandlerFacade implements TranslatorHandlerFacade<Object, Object> {
        private NullValuesHandlerFacade() {
        }

        private record Holder() {
            private static final NullValuesHandlerFacade INSTANCE = new NullValuesHandlerFacade();
        }

        public static NullValuesHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public TranslatorHandler<Object, Object> newHandler(TranslatorTask<Object, Object> task) {
            return new NullValuesHandler(task);
        }

        @Override
        public boolean canHandle(TranslatorTask<Object, Object> task) {
            return task.getObject() == null;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }
    }
}

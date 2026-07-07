package me.tr.jgot.serializer.handlers.impls.utils.regex;

import me.tr.jgot.annotations.translators.handlers.include.Complete;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

public class PatternWithFlagsSerializerHandler extends SerializerHandler<Pattern, Map<String, Object>> {

    private PatternWithFlagsSerializerHandler(SerializerTask<Pattern, Map<String, Object>> task) {
        super(task);
    }


    @Override
    public void handle() {
        Map<String, Object> result = new HashMap<>(
                Map.ofEntries(
                        Map.entry("Pattern", getObject().pattern()),
                        Map.entry("Flags", getObject().flags())
                )
        );

        complete(result);
    }

    @Override
    public PatternWithFlagsSerializerHandlerFacade getFacade() {
        return PatternWithFlagsSerializerHandlerFacade.getInstance();
    }


    public static class PatternWithFlagsSerializerHandlerFacade implements SerializerHandlerFacade<Pattern, Map<String, Object>> {
        private PatternWithFlagsSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final PatternWithFlagsSerializerHandlerFacade INSTANCE = new PatternWithFlagsSerializerHandlerFacade();
        }

        public static PatternWithFlagsSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Pattern, Map<String, Object>> newHandler(SerializerTask<Pattern, Map<String, Object>> task) {
            return new PatternWithFlagsSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Pattern, Map<String, Object>> task) {
            return task.getSource().isAnnotationAssignable(Complete.class) != null;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

        @Override
        public int priority() {
            return SerializerHandlerFacade.super.priority();
        }
    }
}
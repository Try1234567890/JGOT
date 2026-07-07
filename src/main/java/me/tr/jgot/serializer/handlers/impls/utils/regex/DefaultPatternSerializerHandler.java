package me.tr.jgot.serializer.handlers.impls.utils.regex;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.regex.Pattern;

public class DefaultPatternSerializerHandler extends SerializerHandler<Pattern, String> {

    private DefaultPatternSerializerHandler(SerializerTask<Pattern, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        String pattern = getObject().pattern();
        complete(pattern);
    }

    @Override
    public DefaultPatternSerializerHandlerFacade getFacade() {
        return DefaultPatternSerializerHandlerFacade.getInstance();
    }


    public static class DefaultPatternSerializerHandlerFacade implements SerializerHandlerFacade<Pattern, String> {
        private DefaultPatternSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final DefaultPatternSerializerHandlerFacade INSTANCE = new DefaultPatternSerializerHandlerFacade();
        }

        public static DefaultPatternSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Pattern, String> newHandler(SerializerTask<Pattern, String> task) {
            return new DefaultPatternSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Pattern, String> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

        @Override
        public int priority() {
            return -1;
        }
    }
}
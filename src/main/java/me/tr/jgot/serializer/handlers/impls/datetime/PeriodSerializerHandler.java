package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.time.Period;

public class PeriodSerializerHandler extends DatetimeSerializerHandler<Period> {

    protected PeriodSerializerHandler(SerializerTask<Period, Object> task) {
        super(task, () -> "{Y}-{M}-{D}");
    }

    @Override
    public void handleWithFormat(Period value) {
        String asString = getFormat()
                .replace("{Y}", String.valueOf(value.getYears()))
                .replace("{M}", String.valueOf(value.getMonths()))
                .replace("{D}", String.valueOf(value.getDays()));
        complete(asString);
    }

    @Override
    protected long getEpochMillis(Period value) {
        throw new UnsupportedOperationException("");
    }

    @Override
    public TranslatorHandlerFacade<Period, Object> getFacade() {
        return PeriodSerializerHandlerFacade.getInstance();
    }

    public static final class PeriodSerializerHandlerFacade implements SerializerHandlerFacade<Period, Object> {
        private PeriodSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final PeriodSerializerHandlerFacade INSTANCE = new PeriodSerializerHandlerFacade();
        }

        public static PeriodSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Period, Object> newHandler(SerializerTask<Period, Object> task) {
            return new PeriodSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Period, Object> task) {
            return true;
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

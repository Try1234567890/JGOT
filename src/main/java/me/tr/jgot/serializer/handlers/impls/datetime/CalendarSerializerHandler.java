package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public class CalendarSerializerHandler extends DatetimeSerializerHandler<Calendar> {


    private CalendarSerializerHandler(SerializerTask<Calendar, Object> task) {
        super(task, true, () -> "");
    }

    @Override
    public void handleWithFormat(Calendar value) {
        Calendar calendar = getObject();

        // TODO: Maybe serialize the map value too?
        Object result = new HashMap<>(
                Map.ofEntries(
                        Map.entry("Milliseconds", calendar.get(Calendar.MILLISECOND)),
                        Map.entry("TimeZone", calendar.getTimeZone()),
                        Map.entry("Type", calendar.getCalendarType())
                )
        );

        complete(result);
    }

    @Override
    protected long getEpochMillis(Calendar value) {
        return value.getTimeInMillis();
    }

    @Override
    public CalendarSerializerHandlerFacade getFacade() {
        return CalendarSerializerHandlerFacade.getInstance();
    }


    public static class CalendarSerializerHandlerFacade implements SerializerHandlerFacade<Calendar, Object> {
        private CalendarSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final CalendarSerializerHandlerFacade INSTANCE = new CalendarSerializerHandlerFacade();
        }

        public static CalendarSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<Calendar, Object> newHandler(SerializerTask<Calendar, Object> task) {
            return new CalendarSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<Calendar, Object> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

        @Override
        public int priority() {
            // Decrease the priority by 1 to ensure that this handler
            // is called after the other calendar-annotation-handlers
            return -1;
        }
    }
}
package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.nio.file.attribute.FileTime;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

public class FileTimeSerializerHandler extends DatetimeSerializerHandler<FileTime> {
    private final Instant instant;

    protected FileTimeSerializerHandler(SerializerTask<FileTime, Object> task) {
        super(task, true, DateTimeFormatter.ISO_TIME::toString);
        this.instant = getObject().toInstant();
    }

    @Override
    public void handleWithFormat(FileTime value) {
        DateTimeFormatter formatter = newDateTimeFormatter();
        String asString = formatter.format(instant);
        complete(asString);
    }

    @Override
    protected long getEpochMillis(FileTime value) {
        return value.toMillis();
    }

    @Override
    public TranslatorHandlerFacade<FileTime, Object> getFacade() {
        return FileTimeSerializerHandlerFacade.getInstance();
    }

    public static class FileTimeSerializerHandlerFacade implements SerializerHandlerFacade<FileTime, Object> {
        private FileTimeSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final FileTimeSerializerHandlerFacade INSTANCE = new FileTimeSerializerHandlerFacade();
        }

        public static FileTimeSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<FileTime, Object> newHandler(SerializerTask<FileTime, Object> task) {
            return new FileTimeSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<FileTime, Object> task) {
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

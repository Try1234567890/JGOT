package me.tr.jgot.serializer.handlers.impls.datetime;

import me.tr.jgot.annotations.translators.handlers.Format;
import me.tr.jgot.annotations.translators.handlers.datetime.EpochMillis;
import me.tr.jgot.annotations.translators.handlers.datetime.EpochNanos;
import me.tr.jgot.annotations.translators.handlers.datetime.EpochSeconds;
import me.tr.jgot.beans.components.AnnotatedComponent;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;

import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.function.Supplier;

public abstract class DatetimeSerializerHandler<IN> extends SerializerHandler<IN, Object> {
    private final boolean hasEpochMillis;
    private final Format dateFormat;
    private final Supplier<String> defaultFormat;

    protected DatetimeSerializerHandler(SerializerTask<IN, Object> task,
                                        boolean hasEpochMillis,
                                        Supplier<String> defaultFormat) {
        super(task);
        this.hasEpochMillis = hasEpochMillis;
        this.defaultFormat = defaultFormat;
        this.dateFormat = getTask().getSource().getAssignableAnnotationOrNull(Format.class);
    }

    protected DatetimeSerializerHandler(SerializerTask<IN, Object> task,
                                        Supplier<String> defaultFormat) {
        super(task);
        this.hasEpochMillis = false;
        this.defaultFormat = defaultFormat;
        this.dateFormat = getTask().getSource().getAssignableAnnotationOrNull(Format.class);
    }


    public boolean hasEpochMillis() {
        return hasEpochMillis;
    }


    private boolean asEpochNanos() {
        AnnotatedComponent.AnnotationPosition ann = getTask().getSource().isAnnotationAssignable(EpochNanos.class);
        return ann != AnnotatedComponent.AnnotationPosition.TYPE
                || getTask().getTranslatorOptions().USE_EPOCH_NANOS_WHEN_POSSIBLE.get();
    }

    private boolean asEpochMillis() {
        AnnotatedComponent.AnnotationPosition ann = getTask().getSource().isAnnotationAssignable(EpochMillis.class);
        return ann != AnnotatedComponent.AnnotationPosition.TYPE
                || getTask().getTranslatorOptions().USE_EPOCH_MILLIS_WHEN_POSSIBLE.get();
    }

    private boolean asEpochSeconds() {
        AnnotatedComponent.AnnotationPosition ann = getTask().getSource().isAnnotationAssignable(EpochSeconds.class);
        return ann != AnnotatedComponent.AnnotationPosition.TYPE
                || getTask().getTranslatorOptions().USE_EPOCH_SECONDS_WHEN_POSSIBLE.get();
    }

    protected String getFormat() {
        return dateFormat == null ? defaultFormat.get() : dateFormat.value();
    }

    @Override
    public final void handle() {
        IN value = getTask().getObject();
        if (asEpochNanos() && hasEpochMillis()) {
            handleAsEpochNanos(value);
            return;
        }

        if (asEpochMillis() && hasEpochMillis()) {
            handleAsEpochMillis(value);
            return;
        }

        if (asEpochSeconds() && hasEpochMillis()) {
            handleAsEpochSeconds(value);
            return;
        }

        handleWithFormat(value);
    }

    public abstract void handleWithFormat(IN value);

    protected abstract long getEpochMillis(IN value);

    public void handleAsEpochNanos(IN value) {
        long epochMillis = getEpochMillis(value);
        complete(epochMillis * 1_000_000L);
    }

    public void handleAsEpochMillis(IN value) {
        long epochMillis = getEpochMillis(value);
        complete(epochMillis);
    }

    public void handleAsEpochSeconds(IN value) {
        long epochMillis = getEpochMillis(value);
        complete(epochMillis / 1000L);
    }

    protected SimpleDateFormat newSimpleFormatter() {
        return new SimpleDateFormat(getFormat());
    }

    protected DateTimeFormatter newDateTimeFormatter() {
        return DateTimeFormatter.ofPattern(getFormat());
    }
}

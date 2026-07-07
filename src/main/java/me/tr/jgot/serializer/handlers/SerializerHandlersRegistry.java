package me.tr.jgot.serializer.handlers;

import me.tr.jgot.serializer.handlers.impls.IncludeTypeSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.containers.ReferenceSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.containers.arrays.*;
import me.tr.jgot.serializer.handlers.impls.containers.atomics.*;
import me.tr.jgot.serializer.handlers.impls.containers.collections.CollectionSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.containers.collections.bitset.AsBinaryStringBitSetSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.containers.collections.bitset.AsBytesBitSetSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.containers.collections.bitset.AsLongsBitSetSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.containers.maps.MapEntrySerializerHandler;
import me.tr.jgot.serializer.handlers.impls.containers.maps.MapSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.containers.optional.OptionalDoubleSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.containers.optional.OptionalIntSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.containers.optional.OptionalLongSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.containers.optional.OptionalSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.datetime.*;
import me.tr.jgot.serializer.handlers.impls.io.*;
import me.tr.jgot.serializer.handlers.impls.java.ClassSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.java.EnumSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.java.TypeSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.net.address.InetAddressSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.net.uri.URISerializerHandler;
import me.tr.jgot.serializer.handlers.impls.net.uri.URLSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.number.*;
import me.tr.jgot.serializer.handlers.impls.security.AsBytesUUIDSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.security.AsIntegerUUIDSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.security.DefaultUUIDSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.security.StripUUIDSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.utils.CurrencySerializerHandler;
import me.tr.jgot.serializer.handlers.impls.utils.LocaleSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.utils.PropertiesSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.utils.regex.DefaultPatternSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.utils.regex.PatternWithFlagsSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.utils.string.CharsetSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.utils.string.StringBufferSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.utils.string.StringBuilderSerializerHandler;
import me.tr.jgot.serializer.handlers.impls.utils.string.StringJoinerSerializerHandler;
import me.tr.jgot.translator.TranslatorTask;
import me.tr.jgot.translator.handlers.TranslatorHandlerFacade;
import me.tr.jgot.translator.handlers.TranslatorHandlersRegistry;
import me.tr.jgot.translator.handlers.impls.rawObject.RawObjectSerializerHandler;
import me.tr.jgot.translator.handlers.impls.savable.NullValuesHandler;
import me.tr.jgot.translator.handlers.impls.savable.PrimitiveSerializerHandler;
import me.tr.jgot.translator.handlers.impls.savable.WrapperSerializerHandler;
import me.tr.utilities.validators.Preconditions;

import java.util.List;

public class SerializerHandlersRegistry extends TranslatorHandlersRegistry {

    private SerializerHandlersRegistry() {
        registerAll(
                List.of(
                        BooleanArraysSerializerHandler.BooleanArraysSerializerHandlerFacade.getInstance(),
                        ByteArraysSerializerHandler.ByteArraysSerializerHandlerFacade.getInstance(),
                        DoubleArraysSerializerHandler.DoubleArraysSerializerHandlerFacade.getInstance(),
                        FloatArraysSerializerHandler.FloatArraysSerializerHandlerFacade.getInstance(),
                        IntArraysSerializerHandler.IntArraysSerializerHandlerFacade.getInstance(),
                        LongArraysSerializerHandler.LongArraysSerializerHandlerFacade.getInstance(),
                        ObjectArraysSerializerHandler.ObjectArraysSerializerHandlerFacade.getInstance(),
                        ShortArraysSerializerHandler.ShortArraysSerializerHandlerFacade.getInstance(),
                        StringArraysSerializerHandler.StringArraysSerializerHandlerFacade.getInstance(),
                        AtomicBooleanSerializerHandler.AtomicBooleanSerializerHandlerFacade.getInstance(),
                        AtomicIntegerArraySerializerHandler.AtomicIntegerArraySerializerHandlerFacade.getInstance(),
                        AtomicIntegerSerializerHandler.AtomicIntegerSerializerHandlerFacade.getInstance(),
                        AtomicLongArraySerializerHandler.AtomicLongArraySerializerHandlerFacade.getInstance(),
                        AtomicLongSerializerHandler.AtomicLongSerializerHandlerFacade.getInstance(),
                        AtomicReferenceArraySerializerHandler.AtomicReferenceArraySerializerHandlerFacade.getInstance(),
                        AtomicReferenceSerializerHandler.AtomicReferenceSerializerHandlerFacade.getInstance(),
                        AsBinaryStringBitSetSerializerHandler.AsBinaryStringBitSetSerializerHandlerFacade.getInstance(),
                        AsBytesBitSetSerializerHandler.AsBytesBitSetSerializerHandlerFacade.getInstance(),
                        AsLongsBitSetSerializerHandler.AsLongsBitSetSerializerHandlerFacade.getInstance(),
                        CollectionSerializerHandler.CollectionSerializerHandlerFacade.getInstance(),
                        MapEntrySerializerHandler.MapEntrySerializerHandlerFacade.getInstance(),
                        MapSerializerHandler.MapSerializerHandlerFacade.getInstance(),
                        OptionalDoubleSerializerHandler.OptionalDoubleSerializerHandlerFacade.getInstance(),
                        OptionalIntSerializerHandler.OptionalIntSerializerHandlerFacade.getInstance(),
                        OptionalLongSerializerHandler.OptionalLongSerializerHandlerFacade.getInstance(),
                        OptionalSerializerHandler.OptionalSerializerHandlerFacade.getInstance(),
                        ReferenceSerializerHandler.ReferenceSerializerHandlerFacade.getInstance(),
                        LocalDateTimeSerializerHandler.LocalDateTimeSerializerHandlerFacade.getInstance(),
                        CalendarSerializerHandler.CalendarSerializerHandlerFacade.getInstance(),
                        ChronoLocalDateSerializerHandler.ChronoLocalDateSerializerHandlerFacade.getInstance(),
                        ChronoLocalDateTimeSerializerHandler.ChronoLocalDateTimeSerializerHandlerFacade.getInstance(),
                        ChronologySerializerHandler.ChronologySerializerHandlerFacade.getInstance(),
                        ChronoPeriodSerializerHandler.ChronoPeriodSerializerHandlerFacade.getInstance(),
                        ChronoZonedDateTimeSerializerHandler.ChronoZonedDateTimeSerializerHandlerFacade.getInstance(),
                        DayOfWeekAsIntSerializerHandler.DayOfWeekAsIntSerializerHandlerFacade.getInstance(),
                        DayOfWeekAsStringSerializerHandler.DayOfWeekAsStringSerializerHandlerFacade.getInstance(),
                        DurationSerializerHandler.DurationSerializerHandlerFacade.getInstance(),
                        FileTimeSerializerHandler.FileTimeSerializerHandlerFacade.getInstance(),
                        InstantSerializerHandler.InstantSerializerHandlerFacade.getInstance(),
                        JavaDateSerializerHandler.JavaDateSerializerHandlerFacade.getInstance(),
                        LocalDateSerializerHandler.LocalDateSerializerHandlerFacade.getInstance(),
                        LocalTimeSerializerHandler.LocalTimeSerializerHandlerFacade.getInstance(),
                        MonthAsIntSerializerHandler.MonthAsIntSerializerHandlerFacade.getInstance(),
                        MonthAsStringSerializerHandler.MonthAsStringSerializerHandlerFacade.getInstance(),
                        MonthDaySerializerHandler.MonthDaySerializerHandlerFacade.getInstance(),
                        OffsetDateTimeSerializerHandler.OffsetDateTimeSerializerHandlerFacade.getInstance(),
                        OffsetTimeSerializerHandler.OffsetTimeSerializerHandlerFacade.getInstance(),
                        PeriodSerializerHandler.PeriodSerializerHandlerFacade.getInstance(),
                        SimpleTimeZoneAsStringSerializerHandler.SimpleTimeZoneAsStringSerializerHandlerFacade.getInstance(),
                        SimpleTimeZoneSerializerHandler.SimpleTimeZoneSerializerHandlerFacade.getInstance(),
                        TimestampSerializerHandler.TimestampSerializerHandlerFacade.getInstance(),
                        TimeZoneSerializerHandler.TimeZoneSerializerHandlerFacade.getInstance(),
                        YearMonthSerializerHandler.YearMonthSerializerHandlerFacade.getInstance(),
                        YearSerializerHandler.YearSerializerHandlerFacade.getInstance(),
                        ZonedDateTimeSerializerHandler.ZonedDateTimeSerializerHandlerFacade.getInstance(),
                        ZoneOffsetSerializerHandler.ZoneOffsetSerializerHandlerFacade.getInstance(),
                        IncludeTypeSerializerHandler.IncludeTypeSerializerHandlerFacade.getInstance(),
                        AbsoluteFileSerializerHandler.AbsoluteFileSerializerHandlerFacade.getInstance(),
                        AbsolutePathSerializerHandler.AbsolutePathSerializerHandlerFacade.getInstance(),
                        CanonicalFileSerializerHandler.CanonicalFileSerializerHandlerFacade.getInstance(),
                        CanonicalPathSerializerHandler.CanonicalPathSerializerHandlerFacade.getInstance(),
                        FileNameSerializerHandler.FileNameSerializerHandlerFacade.getInstance(),
                        FileSerializerHandler.FileSerializerHandlerFacade.getInstance(),
                        PathNameSerializerHandler.PathNameSerializerHandlerFacade.getInstance(),
                        PathSerializerHandler.PathSerializerHandlerFacade.getInstance(),
                        ClassSerializerHandler.ClassSerializerHandlerFacade.getInstance(),
                        EnumSerializerHandler.EnumSerializerHandlerFacade.getInstance(),
                        TypeSerializerHandler.TypeSerializerHandlerFacade.getInstance(),
                        InetAddressSerializerHandler.InetAddressSerializerHandlerFacade.getInstance(),
                        URISerializerHandler.URISerializerHandlerFacade.getInstance(),
                        URLSerializerHandler.URLSerializerHandlerFacade.getInstance(),
                        BigDecimalSerializerHandler.BigDecimalSerializerHandlerFacade.getInstance(),
                        BigIntegerSerializerHandler.BigIntegerSerializerHandlerFacade.getInstance(),
                        DoubleSummaryStatisticsSerializerHandler.DoubleSummaryStatisticsSerializerHandlerFacade.getInstance(),
                        IntSummaryStatisticsSerializerHandler.IntSummaryStatisticsSerializerHandlerFacade.getInstance(),
                        LongSummaryStatisticsSerializerHandler.LongSummaryStatisticsSerializerHandlerFacade.getInstance(),
                        AsBytesUUIDSerializerHandler.AsBytesUUIDSerializerHandlerFacade.getInstance(),
                        AsIntegerUUIDSerializerHandler.AsIntegerUUIDSerializerHandlerFacade.getInstance(),
                        DefaultUUIDSerializerHandler.DefaultUUIDSerializerHandlerFacade.getInstance(),
                        StripUUIDSerializerHandler.StripUUIDSerializerHandlerFacade.getInstance(),
                        CurrencySerializerHandler.CurrencySerializerHandlerFacade.getInstance(),
                        LocaleSerializerHandler.LocaleSerializerHandlerFacade.getInstance(),
                        PropertiesSerializerHandler.PropertiesSerializerHandlerFacade.getInstance(),
                        DefaultPatternSerializerHandler.DefaultPatternSerializerHandlerFacade.getInstance(),
                        PatternWithFlagsSerializerHandler.PatternWithFlagsSerializerHandlerFacade.getInstance(),
                        CharsetSerializerHandler.CharsetSerializerHandlerFacade.getInstance(),
                        StringBufferSerializerHandler.StringBufferSerializerHandlerFacade.getInstance(),
                        StringBuilderSerializerHandler.StringBuilderSerializerHandlerFacade.getInstance(),
                        StringJoinerSerializerHandler.StringJoinerSerializerHandlerFacade.getInstance(),
                        RawObjectSerializerHandler.RawObjectSerializerHandlerFacade.getInstance(),
                        PrimitiveSerializerHandler.PrimitiveSerializerHandlerFacade.getInstance(),
                        WrapperSerializerHandler.WrapperSerializerHandlerFacade.getInstance(),
                        NullValuesHandler.NullValuesHandlerFacade.getInstance()
                )
        );
    }

    private static class Holder {
        private static final SerializerHandlersRegistry INSTANCE = new SerializerHandlersRegistry();
    }

    public static SerializerHandlersRegistry getInstance() {
        return Holder.INSTANCE;
    }

    @Override
    public List<TranslatorHandlerFacade<Object, Object>> getHandlerFor(TranslatorTask<Object, Object> task) {
        Preconditions.parameterNotNull(task, "task");

        return getHandlerWithInputType(task.getObjectType());
    }
}

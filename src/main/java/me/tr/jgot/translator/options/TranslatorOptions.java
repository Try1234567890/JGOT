package me.tr.jgot.translator.options;

import me.tr.jgot.instancer.strategies.creator.InstanceCreator;
import me.tr.jgot.instancer.strategies.creator.containers.arrays.*;
import me.tr.jgot.instancer.strategies.creator.containers.collections.DequeInstanceCreator;
import me.tr.jgot.instancer.strategies.creator.containers.collections.ListInstanceCreator;
import me.tr.jgot.instancer.strategies.creator.containers.collections.QueueInstanceCreator;
import me.tr.jgot.instancer.strategies.creator.containers.collections.SetInstanceCreator;
import me.tr.jgot.instancer.strategies.creator.containers.maps.ConcurrentMapInstanceCreator;
import me.tr.jgot.instancer.strategies.creator.containers.maps.MapInstanceCreator;
import me.tr.jgot.options.BooleanOption;
import me.tr.jgot.options.MapOption;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TranslatorOptions {
    public final BooleanOption ALLOW_NULL_VALUES = new BooleanOption(true);
    public final BooleanOption ALLOW_EMPTY_CONTAINERS = new BooleanOption(true);

    public final BooleanOption IGNORE_FINAL_FIELDS = new BooleanOption(false);
    public final BooleanOption IGNORE_PRIVATE_FIELDS = new BooleanOption(false);
    public final BooleanOption IGNORE_PROTECTED_FIELDS = new BooleanOption(false);
    public final BooleanOption IGNORE_PUBLIC_FIELDS = new BooleanOption(false);
    public final BooleanOption IGNORE_VOLATILE_FIELDS = new BooleanOption(false);

    public final BooleanOption IGNORE_STATIC_FIELDS = new BooleanOption(true);
    public final BooleanOption IGNORE_TRANSIENT_FIELDS = new BooleanOption(true);


    public final MapOption<Class<?>, InstanceCreator<?>> INSTANCE_CREATORS = new MapOption<>(
            Stream.of(
                    BooleanArrayInstanceCreator.INSTANCE,
                    ByteArrayInstanceCreator.INSTANCE,
                    ShortArrayInstanceCreator.INSTANCE,
                    IntArrayInstanceCreator.INSTANCE,
                    LongArrayInstanceCreator.INSTANCE,
                    FloatArrayInstanceCreator.INSTANCE,
                    DoubleArrayInstanceCreator.INSTANCE,
                    ObjectArrayInstanceCreator.INSTANCE,
                    DequeInstanceCreator.INSTANCE,
                    QueueInstanceCreator.INSTANCE,
                    ListInstanceCreator.INSTANCE,
                    SetInstanceCreator.INSTANCE,
                    ConcurrentMapInstanceCreator.INSTANCE,
                    MapInstanceCreator.INSTANCE
            ).collect(Collectors.toMap((v) -> v.getType().getTypeClass(), v -> v))
    );

    @Override
    public String toString() {
        return "TranslatorOptions[" +
                "ALLOW_NULL_VALUES: " + ALLOW_NULL_VALUES +
                ", ALLOW_EMPTY_CONTAINERS: " + ALLOW_EMPTY_CONTAINERS +
                ", IGNORE_FINAL_FIELDS: " + IGNORE_FINAL_FIELDS +
                ", IGNORE_PRIVATE_FIELDS: " + IGNORE_PRIVATE_FIELDS +
                ", IGNORE_PROTECTED_FIELDS: " + IGNORE_PROTECTED_FIELDS +
                ", IGNORE_PUBLIC_FIELDS: " + IGNORE_PUBLIC_FIELDS +
                ", IGNORE_VOLATILE_FIELDS: " + IGNORE_VOLATILE_FIELDS +
                ", IGNORE_STATIC_FIELDS: " + IGNORE_STATIC_FIELDS +
                ", IGNORE_TRANSIENT_FIELDS: " + IGNORE_TRANSIENT_FIELDS +
                ", INSTANCE_CREATORS: " + INSTANCE_CREATORS +
                ']';
    }
}
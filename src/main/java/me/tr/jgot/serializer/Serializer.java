package me.tr.jgot.serializer;

import me.tr.jgot.beans.components.type.TypeReference;
import me.tr.jgot.exceptions.SerializationException;
import me.tr.jgot.options.BooleanOption;
import me.tr.jgot.options.EnumOption;
import me.tr.jgot.translator.Translator;
import me.tr.jgot.translator.handlers.impls.rawObject.OnDuplicateStrategy;
import me.tr.jgot.translator.options.TranslatorOptions;

public interface Serializer extends Translator {

    <T> T serialize(Object object, TypeReference<T> reference) throws SerializationException;

    @Override
    default <T> T translate(Object object, TypeReference<T> reference) {
        return serialize(object, reference);
    }

    @Override
    SerializerOptions getOptions();

    class SerializerOptions extends TranslatorOptions {
        public final BooleanOption INCLUDE_TYPE_REFERENCE_INTO_RAW_OBJECT = new BooleanOption(false);
        public final BooleanOption USE_EPOCH_NANOS_WHEN_POSSIBLE = new BooleanOption(false);
        public final BooleanOption USE_EPOCH_MILLIS_WHEN_POSSIBLE = new BooleanOption(false);
        public final BooleanOption USE_EPOCH_SECONDS_WHEN_POSSIBLE = new BooleanOption(false);
        public final EnumOption<OnDuplicateStrategy> ON_DUPLICATE_STRATEGY_IN_RAW_OBJECT = new EnumOption<>(OnDuplicateStrategy.EXCPETION);

        @Override
        public String toString() {
            return "SerializerOptions[" +
                    "INCLUDE_TYPE_REFERENCE_INTO_RAW_OBJECT: " + INCLUDE_TYPE_REFERENCE_INTO_RAW_OBJECT +
                    ", USE_EPOCH_NANOS_WHEN_POSSIBLE: " + USE_EPOCH_NANOS_WHEN_POSSIBLE +
                    ", USE_EPOCH_MILLIS_WHEN_POSSIBLE: " + USE_EPOCH_MILLIS_WHEN_POSSIBLE +
                    ", USE_EPOCH_SECONDS_WHEN_POSSIBLE: " + USE_EPOCH_SECONDS_WHEN_POSSIBLE +
                    ", ON_DUPLICATE_STRATEGY_IN_RAW_OBJECT: " + ON_DUPLICATE_STRATEGY_IN_RAW_OBJECT +
                    ", ALLOW_NULL_VALUES: " + ALLOW_NULL_VALUES +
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
}

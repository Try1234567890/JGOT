package me.tr.jgot.deserializer;

import me.tr.jgot.beans.components.type.TypeReference;
import me.tr.jgot.exceptions.DeserializationException;
import me.tr.jgot.translator.Translator;
import me.tr.jgot.translator.options.TranslatorOptions;

public interface Deserializer extends Translator {

    <T> T deserialize(Object object, TypeReference<T> reference) throws DeserializationException;

    @Override
    default <T> T translate(Object object, TypeReference<T> reference) {
        return deserialize(object, reference);
    }

    @Override
    DeserializerOptions getOptions();

    class DeserializerOptions extends TranslatorOptions {
    }
}

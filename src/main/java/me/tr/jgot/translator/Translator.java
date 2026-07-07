package me.tr.jgot.translator;

import me.tr.jgot.beans.components.type.GenericType;
import me.tr.jgot.beans.components.type.TypeReference;
import me.tr.jgot.translator.options.TranslatorOptions;

public interface Translator {

    <T> T translate(Object object, TypeReference<T> reference);

    default <T> T translate(Object object, GenericType<T> type) {
        return translate(object, new TypeReference<>() {
        });
    }

    default <T> T translate(Object object, Class<T> cls) {
        return translate(object, new TypeReference<>() {
        });
    }

    TranslatorOptions getOptions();

}

package me.tr.jgot.components.serializer;

import me.tr.jgot.beans.components.type.TypeReference;
import me.tr.jgot.serializer.Serializer;
import me.tr.jgot.serializer.impls.iterative.ISerializer;

public class SerializerRunner {
    public static final Serializer SERIALIZER = new ISerializer();

    private SerializerRunner() {
    }

    public static <T> T serializeAs(Object obj) {
        return serializerAs(obj, SERIALIZER);
    }

    public static <T> T serializerAs(Object obj, Serializer ser) {
        return ser.serialize(obj, new TypeReference<>() {
        });
    }
}

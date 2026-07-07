package me.tr.jgot.translator.handlers.impls.rawObject;

import me.tr.jgot.utility.Converter;
import me.tr.utilities.validators.Preconditions;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class RawObject {
    // protected because RawObject[(De)Serialization]Handler access it to
    // provide the internal map reference as result.
    protected final Map<String, Object> internalMap = new ConcurrentHashMap<>();

    private RawObject() {

    }

    public static RawObject empty() {
        return new RawObject();
    }

    public static RawObject of(Map<String, Object> rawObject) {
        return empty().with(Preconditions.parameterNotNull(rawObject, "rawObject"));
    }

    public static RawObject of(Map.Entry<String, Object> rawObjectEntry) {
        return empty().insert(Preconditions.parameterNotNull(rawObjectEntry, "rawObjectEntry"));
    }

    public RawObject with(Map<String, Object> rawObject) {
        rawObject.entrySet().forEach(this::insert);
        return this;
    }

    public RawObject insert(Map.Entry<String, Object> rawObjectEntry) {
        return this.insert(
                Preconditions.completeNotNull(rawObjectEntry.getKey(), "cannot insert null or empty keys inside raw objects."),
                rawObjectEntry.getValue());
    }

    public RawObject insert(String key, Object newValue) {
        return insert(key, newValue, OnDuplicateStrategy.EXCPETION);
    }

    public RawObject insert(String key, Object newValue, OnDuplicateStrategy strategy) {
        Preconditions.parameterNotNull(key, "key");
        if (has(key)) {
            Preconditions.simpleNotNull(strategy, OnDuplicateStrategy.EXCPETION).run(this, key, newValue);
            return this;
        }

        internalMap.put(key, newValue);
        return this;
    }

    public Object get(String key) {
        Preconditions.parameterNotNull(key, "key");
        return internalMap.get(key);
    }

    public boolean has(String key) {
        Preconditions.parameterNotNull(key, "key");
        return internalMap.containsKey(key);
    }

    public HashMap<String, Object> asMap() {
        return as((rawObject) -> new HashMap<>(rawObject.internalMap));
    }

    public <T> T as(Converter<RawObject, T> converter) {
        return Preconditions.parameterNotNull(converter, "converter").convert(this);
    }

    @Override
    public String toString() {
        return internalMap.toString();
    }
}

package me.tr.jgot.beans.components.executable.parameters;

import me.tr.jgot.utility.Logger;
import me.tr.utilities.validators.Preconditions;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ArgumentsContainer extends HashMap<String, Object> {
    public ArgumentsContainer() {
    }

    public ArgumentsContainer(int initialCapacity) {
        super(Preconditions.ensure(initialCapacity <= 0, initialCapacity, 16));
    }

    public ArgumentsContainer(Map<? extends String, ?> otherMap) {
        super(Preconditions.simpleNotNull(otherMap, new HashMap<>()));
    }

    @SuppressWarnings("unchecked")
    public <T> Optional<T> getAs(String key, Class<T> type) {
        Preconditions.parameterNotNull(key, "key");
        Preconditions.parameterNotNull(type, "type");

        Object value = get(key);

        if (value == null) {
            Logger.debug("The at key \"" + key + "\" value is null.");
            return Optional.empty();
        }

        if (!type.isAssignableFrom(value.getClass())) {
            Logger.debug("The at key \"" + key + "\" value is not assignable to " + type);
            return Optional.empty();
        }

        return Optional.of((T) value);
    }

    public <T> T getAsOrDefault(String key, Class<T> type, T def) {
        return getAs(key, type).orElse(def);
    }

    public <T> T getAsOrNull(String key, Class<T> type) {
        return getAs(key, type).orElse(null);
    }
}

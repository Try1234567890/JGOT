package me.tr.jgot.translator.handlers.impls.rawObject;

import me.tr.jgot.exceptions.DuplicatedKeyException;
import me.tr.jgot.utility.Logger;

public enum OnDuplicateStrategy {

    REPLACE() {
        @Override
        public void run(RawObject rawObject, String key, Object value) {
            rawObject.internalMap.remove(key);
            rawObject.internalMap.put(key, value);
        }
    },
    REPLACE_IF_NULL() {
        @Override
        public void run(RawObject rawObject, String key, Object value) {
            Object currValue = rawObject.internalMap.get(key);

            if (currValue == null) {
                REPLACE.run(rawObject, key, value);
                return;
            }

            EXCPETION.run(rawObject, key, value);
        }
    },
    EXCPETION() {
        @Override
        public void run(RawObject rawObject, String key, Object value) {
            Object currValue = rawObject.internalMap.get(key);
            throw new DuplicatedKeyException(this + " already contains the key \"" + key + "\" associated to " + currValue + ".");
        }
    },
    SKIP_WITH_WARN_LOG() {
        @Override
        public void run(RawObject rawObject, String key, Object value) {
            Logger.warn("The new value of raw object " + rawObject + " has been skipped because it already contains \"" + key + "\" ");
        }
    },
    SKIP_NEW_VALUE() {
        @Override
        public void run(RawObject rawObject, String key, Object value) {
            Logger.debug("The new value of raw object " + rawObject + " has been skipped because it already contains \"" + key + "\" ");
        }
    };


    public abstract void run(RawObject rawObject, String key, Object value);
}

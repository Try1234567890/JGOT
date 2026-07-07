package me.tr.jgot.translator.options;

import me.tr.jgot.options.BooleanOption;

public class TranslatorTaskOptions {
    public final BooleanOption IGNORE_IF_NOT_COMPLETED = new BooleanOption(false);


    @Override
    public String toString() {
        return "TranslatorTaskOptions[IGNORE_IF_NOT_COMPLETED: " + IGNORE_IF_NOT_COMPLETED + ']';
    }
}
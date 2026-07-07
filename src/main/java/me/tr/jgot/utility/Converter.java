package me.tr.jgot.utility;

public interface Converter<I, O> {

    O convert(I input);

}

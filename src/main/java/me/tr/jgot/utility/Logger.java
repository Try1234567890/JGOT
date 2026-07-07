package me.tr.jgot.utility;

import me.tr.trlogger.loggers.StreamLogger;

public abstract class Logger {
    public static StreamLogger LOGGER = new StreamLogger();

    public static void debug(String msg) {
        LOGGER.debug(msg);
    }

    public static void info(String msg) {
        LOGGER.info(msg);
    }

    public static void warn(String msg) {
        LOGGER.warn(msg);
    }

    public static void error(String msg) {
        LOGGER.error(msg);
    }

    private Logger() throws InstantiationException {
        throw new InstantiationException("Cannot instantiate utility classes.");
    }
}

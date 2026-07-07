package me.tr.jgot.exceptions;

public class GenericError extends RuntimeException {

    public GenericError() {
    }

    public GenericError(String message) {
        super(message);
    }

    public GenericError(String message, Throwable cause) {
        super(message, cause);
    }

    public GenericError(Throwable cause) {
        super(cause);
    }

    public GenericError(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }

}
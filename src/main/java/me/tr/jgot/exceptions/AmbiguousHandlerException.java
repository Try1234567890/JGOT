package me.tr.jgot.exceptions;

public class AmbiguousHandlerException extends GenericError {

    public AmbiguousHandlerException() {
    }

    public AmbiguousHandlerException(String message) {
        super(message);
    }

    public AmbiguousHandlerException(String message, Throwable cause) {
        super(message, cause);
    }

    public AmbiguousHandlerException(Throwable cause) {
        super(cause);
    }

    public AmbiguousHandlerException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}

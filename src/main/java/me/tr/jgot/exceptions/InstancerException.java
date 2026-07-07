package me.tr.jgot.exceptions;

public class InstancerException extends RuntimeException {
    public InstancerException() {
    }

    public InstancerException(String message) {
        super(message);
    }

    public InstancerException(String message, Throwable cause) {
        super(message, cause);
    }

    public InstancerException(Throwable cause) {
        super(cause);
    }

    public InstancerException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}

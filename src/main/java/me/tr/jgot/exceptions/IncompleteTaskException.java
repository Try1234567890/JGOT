package me.tr.jgot.exceptions;

public class IncompleteTaskException extends GenericError {

    public IncompleteTaskException() {
    }

    public IncompleteTaskException(String message) {
        super(message);
    }

    public IncompleteTaskException(String message, Throwable cause) {
        super(message, cause);
    }

    public IncompleteTaskException(Throwable cause) {
        super(cause);
    }

    public IncompleteTaskException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}

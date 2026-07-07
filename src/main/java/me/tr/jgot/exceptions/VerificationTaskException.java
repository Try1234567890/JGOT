package me.tr.jgot.exceptions;

public class VerificationTaskException extends GenericError {

    public VerificationTaskException() {
    }

    public VerificationTaskException(String message) {
        super(message);
    }

    public VerificationTaskException(String message, Throwable cause) {
        super(message, cause);
    }

    public VerificationTaskException(Throwable cause) {
        super(cause);
    }

    public VerificationTaskException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}

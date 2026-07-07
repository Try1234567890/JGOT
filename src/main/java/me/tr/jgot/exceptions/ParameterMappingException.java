package me.tr.jgot.exceptions;

public class ParameterMappingException extends RuntimeException {

    public ParameterMappingException() {
    }

    public ParameterMappingException(String message) {
        super(message);
    }

    public ParameterMappingException(String message, Throwable cause) {
        super(message, cause);
    }

    public ParameterMappingException(Throwable cause) {
        super(cause);
    }

    public ParameterMappingException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}

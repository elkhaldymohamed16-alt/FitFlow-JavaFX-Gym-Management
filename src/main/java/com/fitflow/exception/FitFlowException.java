package com.fitflow.exception;

public class FitFlowException extends Exception {
    public FitFlowException(String message) {
        super(message);
    }
    public FitFlowException(String message, Throwable cause) {
        super(message, cause);
    }
}

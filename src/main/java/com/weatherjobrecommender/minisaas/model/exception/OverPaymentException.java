package com.weatherjobrecommender.minisaas.model.exception;

public class OverPaymentException extends RuntimeException {
    public OverPaymentException(String message) {
        super(message);
    }
}

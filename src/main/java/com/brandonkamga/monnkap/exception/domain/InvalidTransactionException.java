package com.brandonkamga.monnkap.exception.domain;

public class InvalidTransactionException extends RuntimeException {
    
    public InvalidTransactionException(String message) {
        super(message);
    }
}

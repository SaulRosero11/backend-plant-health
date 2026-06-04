package com.springboot.planthealth.domain.exception;

public class CropNotSupportedException extends RuntimeException {
    public CropNotSupportedException(String message) {
        super(message);
    }
}

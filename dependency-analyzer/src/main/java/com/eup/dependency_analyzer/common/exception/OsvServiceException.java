package com.eup.dependency_analyzer.common.exception;

public class OsvServiceException extends RuntimeException{
    public OsvServiceException(String message, Throwable cause){
        super(message, cause);
    }
}

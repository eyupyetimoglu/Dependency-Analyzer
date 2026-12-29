package com.eup.dependency_analyzer.common.exception;

import com.eup.dependency_analyzer.dto.ErrorResponse;
import com.eup.dependency_analyzer.dto.ValidationErrorResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpServerErrorException;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandle {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationErrorResponse> getError(MethodArgumentNotValidException exception){
        Map<String, String> error = new HashMap<>();
        for(FieldError error1 : exception.getBindingResult().getFieldErrors()){
            error.put(error1.getField(),error1.getDefaultMessage());
        }

        ValidationErrorResponse validationErrorResponse = new ValidationErrorResponse("400", error);

        return ResponseEntity.badRequest().body(validationErrorResponse);
    }

    @ExceptionHandler(OsvServiceException.class)
    public ResponseEntity<ErrorResponse> getOsvError(OsvServiceException osvServiceException){
        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setMessage(osvServiceException.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(errorResponse);
    }
}

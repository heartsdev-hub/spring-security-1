package com.spring_security.spring_security_1.exception;

import com.spring_security.spring_security_1.dto.ApiResult;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ApiResult<Void>>handleConflictException(ConflictException exception){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                new ApiResult<>(false, exception.getMessage(), null)
        );
    }
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiResult<Void>> handleBadRequestException(BadRequestException exception){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                new ApiResult<>(false, exception.getMessage(), null)
        );
    }
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResult<Void>> handleResourceNotFoundException(ResourceNotFoundException ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ApiResult<>(false, ex.getMessage(),null)
        );
    }
}

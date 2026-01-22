package com.AirBnb.AirBnbClone.advices;

import com.AirBnb.AirBnbClone.exceptions.DataAlreadyExists;
import com.AirBnb.AirBnbClone.exceptions.ResourceNotFound;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFound.class)
    public ResponseEntity<ApiResponse<?>> resourceNotFoundHandler(ResourceNotFound exception){
        ApiError error = ApiError.builder()
                .status(HttpStatus.NOT_FOUND)
                .message(exception.getMessage())
                .build();
        return new ResponseEntity<>(new ApiResponse<>(error),error.status);
    }

    @ExceptionHandler(DataAlreadyExists.class)
    public ResponseEntity<ApiResponse<?>> dataAlreadyExistsHandler(DataAlreadyExists exception){
        ApiError error = ApiError.builder()
                .status(HttpStatus.NOT_FOUND)
                .message(exception.getMessage())
                .build();
        return new ResponseEntity<>(new ApiResponse<>(error),error.status);
    }
}

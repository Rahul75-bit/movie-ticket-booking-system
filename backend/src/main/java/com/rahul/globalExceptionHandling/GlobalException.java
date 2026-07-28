package com.rahul.globalExceptionHandling;

import com.rahul.response_wrapper.ErrorResponse;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpMediaTypeException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException
{

    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ErrorResponse> handleCustomExceptions(CustomException exception)
    {
        ErrorResponse errorResponse = ErrorResponse.builder()
                .success(false)
                .message(exception.getMessage())
                .status(exception.getHttpStatus().value())
                .fieldErrors(null)
                .build();

        return  ResponseEntity
                .status(exception.getHttpStatus())
                .body(errorResponse);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleBodyInvalidException(HttpMessageNotReadableException exception)
    {

        String message = "Message is not in readable";
        ErrorResponse errorResponse = ErrorResponse.builder()
                .success(false)
                .message(message)
                .status(HttpStatus.BAD_REQUEST.value())
                .fieldErrors(null)
                .build();

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);
    }

    @ExceptionHandler(HttpMediaTypeException.class)
    public ResponseEntity<ErrorResponse> mediaExceptionHandle(HttpMediaTypeException exception)
    {
        ErrorResponse errorResponse = ErrorResponse.builder()
                .success(false)
                .message("Media is not supported")
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .fieldErrors(null)
                .build();
        return  ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(errorResponse);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleOtherExceptions(Exception exception)
    {
        ErrorResponse errorResponse = ErrorResponse.builder()
                .success(false)
                .message("Error Occurred")
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .fieldErrors(null)
                .build();

        return  ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(errorResponse);
    }












}

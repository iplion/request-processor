package com.iplion.requestprocessor.exception;

import com.iplion.requestprocessor.model.response.HttpErrorResponse;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Arrays;
import java.util.stream.Collectors;

@RestControllerAdvice
@Log4j2
public class ApiExceptionHandler {

    private static final int DEFAULT_STACK_TRACE_DEPTH = 10;
    private static final String DEFAULT_BAD_REQUEST_MESSAGE = "Неправильные параметры запроса";
    private static final String DEFAULT_INTERNAL_SERVER_ERROR_MESSAGE = "Внутренняя ошибка сервера";

    private String formatStackTrace(StackTraceElement[] stackTraceElements, int depthStackTrace) {
        return Arrays.stream(stackTraceElements)
            .limit(depthStackTrace)
            .map(StackTraceElement::toString)
            .collect(Collectors.joining("\n"));
    }

    private ResponseEntity<HttpErrorResponse> errorResponseEntity(
        HttpStatus status, Exception e, String message, int depthStackTrace
    ) {
        HttpErrorResponse error = new HttpErrorResponse(
            status.value(),
            status.getReasonPhrase(),
            message
        );

        log.error("{}\n{}", e.getMessage(), formatStackTrace(e.getStackTrace(), depthStackTrace));

        return new ResponseEntity<>(error, status);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<HttpErrorResponse> handleHttpMessageNotReadable(HttpMessageNotReadableException e) {
        return errorResponseEntity(HttpStatus.BAD_REQUEST,
            e,
            DEFAULT_BAD_REQUEST_MESSAGE,
            0);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<HttpErrorResponse> handleValidationException(MethodArgumentNotValidException e) {
        return errorResponseEntity(HttpStatus.BAD_REQUEST,
            e,
            DEFAULT_BAD_REQUEST_MESSAGE,
            0);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<HttpErrorResponse> handleConstraintViolation(ConstraintViolationException e) {
        return errorResponseEntity(HttpStatus.BAD_REQUEST,
            e,
            DEFAULT_BAD_REQUEST_MESSAGE,
            0);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<HttpErrorResponse> handleGenericException(Exception e) {
        return errorResponseEntity(HttpStatus.INTERNAL_SERVER_ERROR,
            e,
            DEFAULT_INTERNAL_SERVER_ERROR_MESSAGE,
            DEFAULT_STACK_TRACE_DEPTH);
    }
}

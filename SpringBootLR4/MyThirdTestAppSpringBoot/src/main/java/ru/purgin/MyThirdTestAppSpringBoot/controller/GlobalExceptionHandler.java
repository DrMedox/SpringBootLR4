package ru.purgin.MyThirdTestAppSpringBoot.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import ru.purgin.MyThirdTestAppSpringBoot.exception.UnsupportedCodeException;
import ru.purgin.MyThirdTestAppSpringBoot.exception.ValidationFailedException;
import ru.purgin.MyThirdTestAppSpringBoot.model.Codes;
import ru.purgin.MyThirdTestAppSpringBoot.model.ErrorCodes;
import ru.purgin.MyThirdTestAppSpringBoot.model.ErrorMessages;
import ru.purgin.MyThirdTestAppSpringBoot.model.Response;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ValidationFailedException.class)
    public ResponseEntity<Response> handleValidation(ValidationFailedException ex) {
        log.error("Validation failed: {}", ex.getMessage());
        Response resp = Response.builder()
                .code(Codes.FAILED)
                .errorCode(ErrorCodes.VALIDATION_EXCEPTION)
                .errorMessage(ErrorMessages.VALIDATION)
                .build();
        return new ResponseEntity<>(resp, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(UnsupportedCodeException.class)
    public ResponseEntity<Response> handleUnsupported(UnsupportedCodeException ex) {
        log.error("Unsupported request: {}", ex.getMessage());
        Response resp = Response.builder()
                .code(Codes.FAILED)
                .errorCode(ErrorCodes.UNSUPPORTED_EXCEPTION)
                .errorMessage(ErrorMessages.UNSUPPORTED)
                .build();
        return new ResponseEntity<>(resp, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Response> handleUnknown(Exception ex) {
        log.error("Unknown error", ex);
        Response resp = Response.builder()
                .code(Codes.FAILED)
                .errorCode(ErrorCodes.UNKNOWN_EXCEPTION)
                .errorMessage(ErrorMessages.UNKNOWN)
                .build();
        return new ResponseEntity<>(resp, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

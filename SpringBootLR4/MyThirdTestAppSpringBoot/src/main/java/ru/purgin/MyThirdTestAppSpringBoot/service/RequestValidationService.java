package ru.purgin.MyThirdTestAppSpringBoot.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import ru.purgin.MyThirdTestAppSpringBoot.exception.ValidationFailedException;

import java.util.stream.Collectors;

@Slf4j
@Service
public class RequestValidationService implements ValidationService {

    @Override
    public void isValid(BindingResult bindingResult) throws ValidationFailedException {
        if (bindingResult.hasErrors()) {
            String message = bindingResult.getFieldErrors().stream()
                    .map(this::fmt)
                    .collect(Collectors.joining("; "));
            log.error("Request validation failed: {}", message);
            throw new ValidationFailedException(message);
        }
    }

    private String fmt(FieldError fe) {
        String desc = fe.getDefaultMessage() != null ? fe.getDefaultMessage() : "invalid";
        return fe.getField() + ": " + desc;
    }
}

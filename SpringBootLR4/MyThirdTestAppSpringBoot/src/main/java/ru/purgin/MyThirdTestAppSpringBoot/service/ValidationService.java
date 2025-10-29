package ru.purgin.MyThirdTestAppSpringBoot.service;

import org.springframework.validation.BindingResult;
import ru.purgin.MyThirdTestAppSpringBoot.exception.ValidationFailedException;

public interface ValidationService {
    void isValid(BindingResult bindingResult) throws ValidationFailedException;
}

package ru.purgin.MyThirdTestAppSpringBoot.model;

import com.fasterxml.jackson.annotation.JsonValue;

public enum ErrorMessages {
    EMPTY(""),
    VALIDATION("Ошибка валидации"),
    UNKNOWN("Произошла непредвиденная ошибка"),
    UNSUPPORTED("Неподдерживаемая ошибка");

    private final String name;

    ErrorMessages(String name) { this.name = name; }

    @JsonValue
    public String getName() { return name; }

    @Override
    public String toString() { return name; }
}

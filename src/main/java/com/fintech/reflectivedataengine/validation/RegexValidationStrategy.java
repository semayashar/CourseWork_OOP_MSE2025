package com.fintech.reflectivedataengine.validation;

import com.fintech.reflectivedataengine.annotations.Regex;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Validation strategy for the {@link Regex} annotation.
 * <p>
 * Converts the field value to a string and checks if it matches the configured regular expression.
 * </p>
 */
public class RegexValidationStrategy implements ValidationStrategy {

    @Override
    public Optional<String> validate(Object value, Annotation annotation, Field field) {
        Regex rx = (Regex) annotation;
        if (value == null) {
            return Optional.empty();
        }

        String stringValue = String.valueOf(value);
        Pattern pattern = Pattern.compile(rx.pattern());
        if (!pattern.matcher(stringValue).matches()) {
            return Optional.of(rx.message());
        }
        return Optional.empty();
    }
}

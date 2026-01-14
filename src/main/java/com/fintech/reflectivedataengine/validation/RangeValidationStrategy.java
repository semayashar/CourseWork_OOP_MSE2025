package com.fintech.reflectivedataengine.validation;

import com.fintech.reflectivedataengine.annotations.Range;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.Optional;

/**
 * Validation strategy for the {@link Range} annotation.
 * <p>
 * Checks whether a numeric field value is within the configured inclusive bounds.
 * </p>
 */
public class RangeValidationStrategy implements ValidationStrategy {

    @Override
    public Optional<String> validate(Object value, Annotation annotation, Field field) {
        Range range = (Range) annotation;
        if (value == null) {
            return Optional.empty();
        }

        if (!(value instanceof Number)) {
            return Optional.of("Range validation applied to non-numeric field: " + field.getName());
        }

        double v = ((Number) value).doubleValue();
        if (v < range.min() || v > range.max()) {
            return Optional.of(range.message());
        }
        return Optional.empty();
    }
}

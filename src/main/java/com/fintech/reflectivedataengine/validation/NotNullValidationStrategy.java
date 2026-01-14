package com.fintech.reflectivedataengine.validation;

import com.fintech.reflectivedataengine.annotations.NotNull;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.Optional;

/**
 * Validation strategy for the {@link NotNull} annotation.
 * <p>
 * Produces an error when the annotated field value is {@code null}.
 * </p>
 */
public class NotNullValidationStrategy implements ValidationStrategy {

    @Override
    public Optional<String> validate(Object value, Annotation annotation, Field field) {
        NotNull nn = (NotNull) annotation;
        if (value == null) {
            return Optional.of(nn.message());
        }
        return Optional.empty();
    }
}

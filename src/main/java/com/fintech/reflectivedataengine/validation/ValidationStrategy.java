package com.fintech.reflectivedataengine.validation;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.Optional;

/**
 * Defines a reusable validation rule that can be applied to a field using annotations.
 * <p>
 * Implementations of this interface encapsulate one validation rule and return an error message
 * when the value is invalid.
 * </p>
 */
public interface ValidationStrategy {

    /**
     * Validates a field value against the provided annotation rule.
     *
     * @param value      current field value (may be {@code null})
     * @param annotation validation annotation instance
     * @param field      field being validated
     * @return an {@link Optional} containing an error message when invalid, otherwise empty
     */
    Optional<String> validate(Object value, Annotation annotation, Field field);
}

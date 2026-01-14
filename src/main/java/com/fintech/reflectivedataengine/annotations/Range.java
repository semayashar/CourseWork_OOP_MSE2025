package com.fintech.reflectivedataengine.annotations;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;

/**
 * Validates that a numeric field value falls within the given inclusive range.
 * <p>
 * This annotation is intended for numeric types such as {@code int}, {@code double},
 * or their wrapper equivalents.
 * </p>
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(FIELD)
public @interface Range {

    /**
     * Inclusive minimum allowed value.
     *
     * @return minimum value
     */
    double min();

    /**
     * Inclusive maximum allowed value.
     *
     * @return maximum value
     */
    double max();

    /**
     * Message returned when the value is outside the allowed range.
     *
     * @return validation error message
     */
    String message() default "Value out of allowed range";
}

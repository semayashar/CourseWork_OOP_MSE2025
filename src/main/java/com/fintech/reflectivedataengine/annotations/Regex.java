package com.fintech.reflectivedataengine.annotations;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;

/**
 * Validates that the string form of a field matches a required regular expression.
 * <p>
 * The validator checks {@code String.valueOf(value)} against the provided {@link #pattern()}.
 * </p>
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(FIELD)
public @interface Regex {

    /**
     * Regular expression pattern that the value must match.
     *
     * @return regex pattern
     */
    String pattern();

    /**
     * Message returned when the value does not match the pattern.
     *
     * @return validation error message
     */
    String message() default "Value does not match required pattern";
}

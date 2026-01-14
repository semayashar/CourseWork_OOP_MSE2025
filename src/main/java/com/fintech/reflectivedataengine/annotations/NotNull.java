package com.fintech.reflectivedataengine.annotations;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;

/**
 * Marks a field as required during validation.
 * <p>
 * If the value of the field is {@code null}, the validator will return the configured error message.
 * </p>
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(FIELD)
public @interface NotNull {

    /**
     * Message returned when the field value is {@code null}.
     *
     * @return validation error message
     */
    String message() default "Field must not be null";
}

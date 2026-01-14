package com.fintech.reflectivedataengine.annotations;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.TYPE;

/**
 * Declares the delimiter used in a flat file so the parser can split each line correctly.
 * <p>
 * This annotation must be placed on the target POJO class.
 * </p>
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(TYPE)
public @interface FileSource {

    /**
     * The delimiter used to split a record line (for example: "|", ",", ";").
     *
     * @return the delimiter string
     */
    String delimiter();
}

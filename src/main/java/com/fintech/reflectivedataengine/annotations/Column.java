package com.fintech.reflectivedataengine.annotations;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;

/**
 * Maps a POJO field to a specific column position in a delimited text record.
 * <p>
 * The column index is zero-based and is used by the parser to read values from the split line.
 * </p>
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(FIELD)
public @interface Column {

    /**
     * Zero-based index of the column in the source record.
     *
     * @return column index (0-based)
     */
    int index();

    /**
     * Optional logical name of the column, used for readability and documentation.
     *
     * @return column name (optional)
     */
    String name() default "";
}

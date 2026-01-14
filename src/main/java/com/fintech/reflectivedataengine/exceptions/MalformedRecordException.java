package com.fintech.reflectivedataengine.exceptions;

/**
 * Unchecked exception thrown when a flat-file record cannot be parsed into the target POJO.
 * <p>
 * Typical causes include invalid numeric values, invalid date formats, unsupported field types,
 * or missing required values for primitive fields.
 * </p>
 */
public class MalformedRecordException extends RuntimeException {

    /**
     * Creates a new exception with a descriptive message.
     *
     * @param message error description
     */
    public MalformedRecordException(String message) {
        super(message);
    }

    /**
     * Creates a new exception with a descriptive message and the original cause.
     *
     * @param message error description
     * @param cause   root cause
     */
    public MalformedRecordException(String message, Throwable cause) {
        super(message, cause);
    }
}

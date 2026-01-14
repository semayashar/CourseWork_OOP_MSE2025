package com.fintech.reflectivedataengine.sample;

import com.fintech.reflectivedataengine.annotations.Column;
import com.fintech.reflectivedataengine.annotations.FileSource;

/**
 * Example POJO used to demonstrate boolean parsing from a flat file.
 * <p>
 * Expected format (comma-delimited): {@code active}
 * </p>
 */
@FileSource(delimiter = ",")
public class BooleanSample {

    @Column(index = 0)
    private boolean active;

    public BooleanSample() {
    }

    /**
     * Indicates whether the record is active.
     *
     * @return {@code true} if active, otherwise {@code false}
     */
    public boolean isActive() {
        return active;
    }
}

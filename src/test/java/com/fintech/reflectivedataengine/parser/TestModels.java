package com.fintech.reflectivedataengine.parser;

import com.fintech.reflectivedataengine.annotations.Column;
import com.fintech.reflectivedataengine.annotations.FileSource;

import java.math.BigDecimal;

public final class TestModels {

    private TestModels() {}

    public static class NoFileSourcePojo {
        public NoFileSourcePojo() {}
        @Column(index = 0)
        private String value;
    }

    @FileSource(delimiter = ",")
    public static class UnsupportedTypePojo {
        public UnsupportedTypePojo() {}
        @Column(index = 0)
        private BigDecimal amount; // unsupported type
    }

    @FileSource(delimiter = ",")
    public static class InvalidBooleanPojo {
        public InvalidBooleanPojo() {}
        @Column(index = 0)
        private boolean active;

        public boolean isActive() {
            return active;
        }
    }
}

package com.fintech.reflectivedataengine.validation;

import com.fintech.reflectivedataengine.annotations.Range;

public final class ValidationModels {

    private ValidationModels() {}

    public static class RangeOnStringPojo {
        public RangeOnStringPojo() {}

        @Range(min = 1, max = 10)
        private String text;
    }
}

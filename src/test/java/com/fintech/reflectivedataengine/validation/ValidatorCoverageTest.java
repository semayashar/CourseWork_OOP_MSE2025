package com.fintech.reflectivedataengine.validation;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ValidatorCoverageTest {

    @Test
    void validate_nullList_throwsIllegalArgumentException() {
        Validator validator = new Validator();
        assertThrows(IllegalArgumentException.class, () -> validator.validate(null));
    }

    @Test
    void validate_listWithNullObject_skipsNullSafely() throws Exception {
        Validator validator = new Validator();

        ValidationModels.RangeOnStringPojo obj = new ValidationModels.RangeOnStringPojo();
        setField(obj, "text", "abc");

        List<ValidationModels.RangeOnStringPojo> input = Arrays.asList(null, obj);

        Map<ValidationModels.RangeOnStringPojo, Set<String>> result = validator.validate(input);

        assertTrue(result.containsKey(obj));
    }

    @Test
    void validate_rangeAppliedToNonNumericField_returnsErrorMessage() throws Exception {
        Validator validator = new Validator();

        ValidationModels.RangeOnStringPojo obj = new ValidationModels.RangeOnStringPojo();
        setField(obj, "text", "hello");

        Map<ValidationModels.RangeOnStringPojo, Set<String>> result = validator.validate(List.of(obj));
        Set<String> errors = result.get(obj);

        assertNotNull(errors);
        assertTrue(errors.stream().anyMatch(e -> e.contains("Range validation applied to non-numeric field")));
    }

    private static void setField(Object obj, String fieldName, Object value) throws Exception {
        Field f = obj.getClass().getDeclaredField(fieldName);
        if (!f.canAccess(obj)) {
            f.setAccessible(true);
        }
        f.set(obj, value);
    }
}

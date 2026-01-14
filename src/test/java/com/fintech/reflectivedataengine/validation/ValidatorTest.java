// File: src/test/java/com/fintech/reflectivedataengine/validation/ValidatorTest.java
package com.fintech.reflectivedataengine.validation;

import com.fintech.reflectivedataengine.sample.CustomerUpdate;
import com.fintech.reflectivedataengine.sample.SecurityAudit;
import com.fintech.reflectivedataengine.sample.TransactionLog;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class ValidatorTest {

    @Test
    void validate_transactionLog_hasRegexAndNotNullViolations() throws Exception {
        TransactionLog tx = new TransactionLog();
        setField(tx, "transactionId", "BAD-ID");
        setField(tx, "amount", 12.0);
        setField(tx, "date", null);

        Validator validator = new Validator();
        Map<TransactionLog, Set<String>> result = validator.validate(List.of(tx));

        assertTrue(result.containsKey(tx));
        Set<String> errors = result.get(tx);

        assertNotNull(errors);
        assertTrue(errors.contains("Transaction ID must match TX-######"));
        assertTrue(errors.contains("Date is required"));
        assertFalse(errors.contains("Amount must be between 0.01 and 1000000.00"));
    }

    @Test
    void validate_customerUpdate_valid_noErrors() throws Exception {
        CustomerUpdate cu = new CustomerUpdate();
        setField(cu, "name", "Alice");
        setField(cu, "email", "alice@example.com");
        setField(cu, "age", 30);

        Validator validator = new Validator();
        Map<CustomerUpdate, Set<String>> result = validator.validate(List.of(cu));

        assertEquals(1, result.size());
        assertTrue(result.get(cu).isEmpty());
    }

    @Test
    void validate_securityAudit_rangeViolation() throws Exception {
        SecurityAudit audit = new SecurityAudit();
        setField(audit, "ipAddress", "10.0.0.1");
        setField(audit, "severity", 10);

        Validator validator = new Validator();
        Map<SecurityAudit, Set<String>> result = validator.validate(List.of(audit));

        Set<String> errors = result.get(audit);
        assertNotNull(errors);
        assertTrue(errors.contains("Severity must be between 1 and 5"));
    }

    @Test
    void validate_notNullTriggered_onlyWhenNull() throws Exception {
        CustomerUpdate cu = new CustomerUpdate();
        setField(cu, "name", null);
        setField(cu, "email", "alice@example.com");
        setField(cu, "age", 20);

        Validator validator = new Validator();
        Map<CustomerUpdate, Set<String>> result = validator.validate(List.of(cu));

        Set<String> errors = result.get(cu);
        assertTrue(errors.contains("Name is required"));
        assertFalse(errors.contains("Email is required"));
    }

    @Test
    void validate_regexIgnoredWhenNullAndNotNullAbsent() throws Exception {
        TransactionLog tx = new TransactionLog();
        setField(tx, "transactionId", null); // @NotNull exists -> should produce NotNull error, not regex
        setField(tx, "amount", 5.0);
        setField(tx, "date", LocalDate.of(2026, 1, 12));

        Validator validator = new Validator();
        Map<TransactionLog, Set<String>> result = validator.validate(List.of(tx));

        Set<String> errors = result.get(tx);
        assertTrue(errors.contains("Transaction ID is required"));
        assertFalse(errors.contains("Transaction ID must match TX-######"));
    }

    private static void setField(Object obj, String fieldName, Object value) throws Exception {
        Field f = obj.getClass().getDeclaredField(fieldName);
        if (!f.canAccess(obj)) {
            f.setAccessible(true);
        }
        f.set(obj, value);
    }
}

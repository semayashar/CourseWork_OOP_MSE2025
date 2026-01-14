package com.fintech.reflectivedataengine;

import com.fintech.reflectivedataengine.parser.GenericFileParser;
import com.fintech.reflectivedataengine.sample.CustomerUpdate;
import com.fintech.reflectivedataengine.sample.SecurityAudit;
import com.fintech.reflectivedataengine.sample.TransactionLog;
import com.fintech.reflectivedataengine.validation.Validator;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Small console demo showing how to use the ReflectiveDataEngine library.
 * <p>
 * It parses sample flat files into POJOs and then validates them using the annotation-based validator.
 * </p>
 */
public class DemoApp {

    /**
     * Entry point for running the demo.
     *
     * @param args command-line arguments (not used)
     * @throws Exception if parsing fails or files cannot be read
     */
    public static void main(String[] args) throws Exception {
        GenericFileParser parser = new GenericFileParser();
        Validator validator = new Validator();

        String transactionsPath = "src/test/resources/transactions.txt";
        String customersPath = "src/test/resources/customers.csv";
        String auditsPath = "src/test/resources/audits.txt";

        List<TransactionLog> transactions = parser.parse(transactionsPath, TransactionLog.class);
        List<CustomerUpdate> customers = parser.parse(customersPath, CustomerUpdate.class);
        List<SecurityAudit> audits = parser.parse(auditsPath, SecurityAudit.class);

        Map<TransactionLog, Set<String>> txErrors = validator.validate(transactions);
        Map<CustomerUpdate, Set<String>> customerErrors = validator.validate(customers);
        Map<SecurityAudit, Set<String>> auditErrors = validator.validate(audits);

        System.out.println("===== TRANSACTION LOGS =====");
        printErrors(txErrors);

        System.out.println("\n===== CUSTOMER UPDATES =====");
        printErrors(customerErrors);

        System.out.println("\n===== SECURITY AUDITS =====");
        printErrors(auditErrors);

        System.out.println("\nDONE.");
    }

    private static <T> void printErrors(Map<T, Set<String>> results) {
        for (Map.Entry<T, Set<String>> entry : results.entrySet()) {
            T obj = entry.getKey();
            Set<String> errors = entry.getValue();

            System.out.println(obj.getClass().getSimpleName() + " -> errors: " + errors.size());
            for (String e : errors) {
                System.out.println("  - " + e);
            }
        }
    }
}

package com.fintech.reflectivedataengine.sample;

import com.fintech.reflectivedataengine.annotations.Column;
import com.fintech.reflectivedataengine.annotations.FileSource;
import com.fintech.reflectivedataengine.annotations.NotNull;
import com.fintech.reflectivedataengine.annotations.Range;
import com.fintech.reflectivedataengine.annotations.Regex;

import java.time.LocalDate;

/**
 * Example POJO representing a transaction record in a pipe-delimited file.
 * <p>
 * Expected format: {@code transactionId|amount|date}
 * </p>
 */
@FileSource(delimiter = "|")
public class TransactionLog {

    @Column(index = 0, name = "transaction_id")
    @NotNull(message = "Transaction ID is required")
    @Regex(pattern = "TX-[0-9]{6}", message = "Transaction ID must match TX-######")
    private String transactionId;

    @Column(index = 1, name = "amount")
    @Range(min = 0.01, max = 1_000_000.00, message = "Amount must be between 0.01 and 1000000.00")
    private double amount;

    @Column(index = 2, name = "date")
    @NotNull(message = "Date is required")
    private LocalDate date;

    public TransactionLog() {
    }

    /**
     * Returns the transaction identifier.
     *
     * @return transaction ID
     */
    public String getTransactionId() {
        return transactionId;
    }

    /**
     * Returns the transaction amount.
     *
     * @return amount
     */
    public double getAmount() {
        return amount;
    }

    /**
     * Returns the transaction date.
     *
     * @return transaction date
     */
    public LocalDate getDate() {
        return date;
    }
}

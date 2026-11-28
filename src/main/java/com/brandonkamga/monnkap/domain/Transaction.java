
package com.brandonkamga.monnkap.domain;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

import com.brandonkamga.monnkap.exception.domain.InvalidTransactionException;

public class Transaction {

    private final UUID num;
    private String description;
    private BigDecimal amount;
    private TransactionType transactionType;

    public Transaction(
            String description,
            BigDecimal amount,
            TransactionType transactionType) {

        this(
            UUID.randomUUID(),
            description,
            amount,
            transactionType
        );
    }

    public Transaction(
            UUID num,
            String description,
            BigDecimal amount,
            TransactionType transactionType) {

        if (num == null) {
            throw new InvalidTransactionException(
                "Transaction ID must not be null"
            );
        }

        this.num = num;

        changeDescription(description);
        changeAmount(amount);
        changeTransactionType(transactionType);
    }

    public UUID getNum() {
        return num;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void changeDescription(String description) {

        if (description == null || description.isBlank()) {
            throw new InvalidTransactionException(
                "Transaction description must not be empty"
            );
        }

        if (description.contains(";")) {
            throw new InvalidTransactionException(
                "Transaction description must not contain ';'"
            );
        }

        this.description = description.trim();
    }

    public void changeAmount(BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidTransactionException(
                "Transaction amount must be greater than zero"
            );
        }

        this.amount = amount;
    }

    public void changeTransactionType(TransactionType transactionType) {

        if (transactionType == null) {
            throw new InvalidTransactionException(
                "Transaction type must not be null"
            );
        }

        this.transactionType = transactionType;
    }

    public String toStorageFormat() {
        return num + ";" + amount + ";" + description + ";" + transactionType;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "num=" + num +
                ", description='" + description + '\'' +
                ", amount=" + amount +
                ", transactionType=" + transactionType +
                '}';
    }
}

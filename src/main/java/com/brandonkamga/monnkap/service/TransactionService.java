package com.brandonkamga.monnkap.service;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.brandonkamga.monnkap.domain.Transaction;
import com.brandonkamga.monnkap.domain.TransactionType;

public interface TransactionService {
    
    void addTransaction(Transaction t) throws IOException;

    List<Transaction> getAllTransactions() throws IOException;
    Optional <Transaction> getTransactionByNum(UUID num) throws IOException;

    Optional<Transaction> updateDescriptionTransactionByNum(UUID num, String description) throws IOException;
    Optional<Transaction> updateAmountTransactionByNum(UUID num, BigDecimal amount) throws IOException;
    Optional<Transaction> updateTypeTransactionByNum(UUID num, TransactionType type) throws IOException;
    
}

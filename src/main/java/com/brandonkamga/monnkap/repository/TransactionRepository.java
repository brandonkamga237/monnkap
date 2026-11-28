package com.brandonkamga.monnkap.repository;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.brandonkamga.monnkap.domain.Transaction;
import com.brandonkamga.monnkap.domain.TransactionType;

public interface TransactionRepository {

    void save(Transaction t) throws IOException;

    List<Transaction> getAll() throws IOException;
    Optional<Transaction> getByNum(UUID num) throws IOException;

    Optional<Transaction> updateDescriptionByNum(UUID num, String description) throws IOException;
    Optional<Transaction> updateAmountByNum(UUID num, BigDecimal amount) throws IOException;
    Optional<Transaction> updateTypeByNum(UUID num, TransactionType type) throws IOException;
    
}
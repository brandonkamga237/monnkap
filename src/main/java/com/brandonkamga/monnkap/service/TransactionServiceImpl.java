package com.brandonkamga.monnkap.service;

import java.io.IOException;
import java.math.BigDecimal;
import java.security.PublicKey;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.brandonkamga.monnkap.domain.Transaction;
import com.brandonkamga.monnkap.domain.TransactionType;
import com.brandonkamga.monnkap.repository.TransactionRepository;

public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionServiceImpl(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public void addTransaction(Transaction t) throws IOException {
        transactionRepository.save(t);
    }

    @Override 
    public List<Transaction> getAllTransactions() throws IOException {
        return transactionRepository.getAll();
    }

    @Override 
    public Optional<Transaction> getTransactionByNum(UUID num) throws IOException {
        return transactionRepository.getByNum(num);
    }


    @Override
    public Optional<Transaction> updateDescriptionTransactionByNum(UUID num, String description) throws IOException {
        return transactionRepository.updateDescriptionByNum(num, description);
    }

    @Override
    public Optional<Transaction> updateAmountTransactionByNum(UUID num, BigDecimal amount) throws IOException {
        return transactionRepository.updateAmountByNum(num, amount);
    }

    @Override
    public Optional<Transaction> updateTypeTransactionByNum(UUID num, TransactionType type) throws IOException {
        return transactionRepository.updateTypeByNum(num, type);
    }


}
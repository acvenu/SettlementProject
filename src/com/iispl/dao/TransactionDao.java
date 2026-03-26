package com.iispl.dao;

import com.iispl.entity.Transaction;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface TransactionDao {

    void saveTransaction(Transaction transaction);

    void saveAllTransactions(List<Transaction> transactions);

    List<Transaction> getAllTransactions();

    List<Transaction> getTransactionsByDate(LocalDate date);

    List<Transaction> getSuccessfulTransactions();

    List<Transaction> getEligibleTransactionsForBatch();

    Transaction getTransactionById(UUID txnId);

    void updateApprovalStatus(UUID txnId, String approvalStatus);

    void linkTransactionsToBatch(UUID batchId, List<UUID> txnIds);
}
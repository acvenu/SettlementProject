package com.iispl.service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import com.iispl.entity.Transaction;

public interface TransactionService {

    void uploadTransactionsFromExcelToDb(String sourceName);

    void saveTransaction(Transaction transaction);

    List<Transaction> getAllTransactions();

    List<Transaction> getTransactionsByDate(LocalDate date);

    List<Transaction> getSuccessfulTransactions();

    void approveTransaction(UUID txnId);

    void rejectTransaction(UUID txnId);
}
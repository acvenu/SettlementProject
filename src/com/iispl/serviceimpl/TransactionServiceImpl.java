package com.iispl.serviceimpl;

import com.iispl.dao.SourceDao;
import com.iispl.dao.TransactionDao;
import com.iispl.daoimpl.SourceDaoImpl;
import com.iispl.daoimpl.TransactionDaoImpl;
import com.iispl.entity.SourceSystem;
import com.iispl.entity.Transaction;
import com.iispl.service.TransactionService;
import com.iispl.utility.ExcelUtility;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class TransactionServiceImpl implements TransactionService {

    private final SourceDao sourceDao = new SourceDaoImpl();
    private final TransactionDao transactionDao = new TransactionDaoImpl();
    private final ExcelUtility excelUtility = new ExcelUtility();

    @Override
    public void uploadTransactionsFromExcelToDb(String sourceName) {
        SourceSystem source = sourceDao.getSourceByName(sourceName);

        if (source == null) {
            throw new RuntimeException("Source not found: " + sourceName);
        }

        List<Transaction> transactions = excelUtility.readTransactionsFromExcel(source);

        transactionDao.saveAllTransactions(transactions);

        System.out.println("Uploaded " + transactions.size() + " transactions from " + sourceName);
    }

    @Override
    public void saveTransaction(Transaction transaction) {
        transactionDao.saveTransaction(transaction);
    }

    @Override
    public List<Transaction> getAllTransactions() {
        return transactionDao.getAllTransactions();
    }

    @Override
    public List<Transaction> getTransactionsByDate(LocalDate date) {
        return transactionDao.getTransactionsByDate(date);
    }

    @Override
    public List<Transaction> getSuccessfulTransactions() {
        return transactionDao.getSuccessfulTransactions();
    }

    @Override
    public void approveTransaction(UUID txnId) {
        transactionDao.updateApprovalStatus(txnId, "CHECKER_APPROVED");
    }

    @Override
    public void rejectTransaction(UUID txnId) {
        transactionDao.updateApprovalStatus(txnId, "CHECKER_REJECTED");
    }
}
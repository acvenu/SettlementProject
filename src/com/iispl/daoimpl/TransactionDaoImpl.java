package com.iispl.daoimpl;

import com.iispl.connectionpool.ConnectionPool;
import com.iispl.dao.TransactionDao;
import com.iispl.entity.Transaction;
import com.iispl.enums.*;

import javax.sql.DataSource;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class TransactionDaoImpl implements TransactionDao {

    private final DataSource ds = ConnectionPool.getDataSource();

    @Override
    public void saveTransaction(Transaction t) {
        String sql = "INSERT INTO transactions " +
                "(txn_id, source_id, from_bank, to_bank, amount, channel, crdr, transaction_status, approval_status, txn_time, batch_id) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection c = ds.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            setTransactionParams(p, t);
            p.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("Error saving transaction", e);
        }
    }

    @Override
    public void saveAllTransactions(List<Transaction> list) {
        String sql = "INSERT INTO transactions " +
                "(txn_id, source_id, from_bank, to_bank, amount, channel, crdr, transaction_status, approval_status, txn_time, batch_id) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection c = ds.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            for (Transaction t : list) {
                setTransactionParams(p, t);
                p.addBatch();
            }

            p.executeBatch();

        } catch (Exception e) {
            throw new RuntimeException("Error saving transactions in bulk", e);
        }
    }

    @Override
    public List<Transaction> getAllTransactions() {
        String sql = "SELECT * FROM transactions";
        List<Transaction> list = new ArrayList<>();

        try (Connection c = ds.getConnection();
             PreparedStatement p = c.prepareStatement(sql);
             ResultSet r = p.executeQuery()) {

            while (r.next()) {
                list.add(mapRow(r));
            }

        } catch (Exception e) {
            throw new RuntimeException("Error fetching all transactions", e);
        }

        return list;
    }

    @Override
    public List<Transaction> getTransactionsByDate(LocalDate date) {
        String sql = "SELECT * FROM transactions WHERE DATE(txn_time) = ?";
        List<Transaction> list = new ArrayList<>();

        try (Connection c = ds.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setDate(1, Date.valueOf(date));

            try (ResultSet r = p.executeQuery()) {
                while (r.next()) {
                    list.add(mapRow(r));
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Error fetching transactions by date", e);
        }

        return list;
    }

    @Override
    public List<Transaction> getSuccessfulTransactions() {
        String sql = "SELECT * FROM transactions WHERE transaction_status = 'SUCCESS'";
        List<Transaction> list = new ArrayList<>();

        try (Connection c = ds.getConnection();
             PreparedStatement p = c.prepareStatement(sql);
             ResultSet r = p.executeQuery()) {

            while (r.next()) {
                list.add(mapRow(r));
            }

        } catch (Exception e) {
            throw new RuntimeException("Error fetching successful transactions", e);
        }

        return list;
    }

    @Override
    public List<Transaction> getEligibleTransactionsForBatch() {
        String sql = "SELECT * FROM transactions " +
                "WHERE transaction_status = 'SUCCESS' " +
                "AND approval_status = 'CHECKER_APPROVED' " +
                "AND batch_id IS NULL";

        List<Transaction> list = new ArrayList<>();

        try (Connection c = ds.getConnection();
             PreparedStatement p = c.prepareStatement(sql);
             ResultSet r = p.executeQuery()) {

            while (r.next()) {
                list.add(mapRow(r));
            }

        } catch (Exception e) {
            throw new RuntimeException("Error fetching eligible transactions", e);
        }

        return list;
    }

    @Override
    public Transaction getTransactionById(UUID txnId) {
        String sql = "SELECT * FROM transactions WHERE txn_id = ?";

        try (Connection c = ds.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setObject(1, txnId);

            try (ResultSet r = p.executeQuery()) {
                if (r.next()) {
                    return mapRow(r);
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Error fetching transaction by id", e);
        }

        return null;
    }

    @Override
    public void updateApprovalStatus(UUID txnId, String approvalStatus) {
        String sql = "UPDATE transactions SET approval_status = ? WHERE txn_id = ?";

        try (Connection c = ds.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, approvalStatus);
            p.setObject(2, txnId);

            p.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("Error updating approval status", e);
        }
    }

    @Override
    public void linkTransactionsToBatch(UUID batchId, List<UUID> txnIds) {
        String sql = "UPDATE transactions SET batch_id = ? WHERE txn_id = ?";

        try (Connection c = ds.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            for (UUID txnId : txnIds) {
                p.setObject(1, batchId);
                p.setObject(2, txnId);
                p.addBatch();
            }

            p.executeBatch();

        } catch (Exception e) {
            throw new RuntimeException("Error linking transactions to batch", e);
        }
    }

    // 🔥 Helper method (important for clean code)
    private void setTransactionParams(PreparedStatement p, Transaction t) throws SQLException {
        p.setObject(1, t.getTxnId());
        p.setObject(2, t.getSourceId());
        p.setString(3, t.getFromBank().name());
        p.setString(4, t.getToBank().name());
        p.setBigDecimal(5, t.getAmount());
        p.setString(6, t.getChannel().name());
        p.setString(7, t.getCrdr().name());
        p.setString(8, t.getTransactionStatus().name());
        p.setString(9, t.getApprovalStatus().name());
        p.setTimestamp(10, Timestamp.valueOf(t.getTxnTime()));
        p.setObject(11, t.getBatchId());
    }

    // 🔥 Mapping DB → Object
    private Transaction mapRow(ResultSet r) throws Exception {
        Transaction t = new Transaction();

        t.setTxnId((UUID) r.getObject("txn_id"));
        t.setSourceId((UUID) r.getObject("source_id"));
        t.setFromBank(BankName.valueOf(r.getString("from_bank")));
        t.setToBank(BankName.valueOf(r.getString("to_bank")));
        t.setAmount(r.getBigDecimal("amount"));
        t.setChannel(Channel.valueOf(r.getString("channel")));
        t.setCrdr(CreditOrDebit.valueOf(r.getString("crdr")));
        t.setTransactionStatus(TransactionStatus.valueOf(r.getString("transaction_status")));
        t.setApprovalStatus(ApprovalStatus.valueOf(r.getString("approval_status")));
        t.setTxnTime(r.getTimestamp("txn_time").toLocalDateTime());

        Object batchObj = r.getObject("batch_id");
        if (batchObj != null) {
            t.setBatchId((UUID) batchObj);
        }

        return t;
    }
}
package com.iispl.entity;

import com.iispl.enums.Channel;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

public class Batch {

    private UUID batchId;
    private Channel channel;
    private Set<Transaction> transactions;
    private long transactionCount;
    private BigDecimal totalBatchAmount;
    private LocalDateTime batchCreationTime;
    private UUID settlementId;

    public Batch() {
    }

    public Batch(UUID batchId, Channel channel, Set<Transaction> transactions,
                 long transactionCount, BigDecimal totalBatchAmount,
                 LocalDateTime batchCreationTime, UUID settlementId) {
        this.batchId = batchId;
        this.channel = channel;
        this.transactions = transactions;
        this.transactionCount = transactionCount;
        this.totalBatchAmount = totalBatchAmount;
        this.batchCreationTime = batchCreationTime;
        this.settlementId = settlementId;
    }

    public UUID getBatchId() {
        return batchId;
    }

    public void setBatchId(UUID batchId) {
        this.batchId = batchId;
    }

    public Channel getChannel() {
        return channel;
    }

    public void setChannel(Channel channel) {
        this.channel = channel;
    }

    public Set<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(Set<Transaction> transactions) {
        this.transactions = transactions;
    }

    public long getTransactionCount() {
        return transactionCount;
    }

    public void setTransactionCount(long transactionCount) {
        this.transactionCount = transactionCount;
    }

    public BigDecimal getTotalBatchAmount() {
        return totalBatchAmount;
    }

    public void setTotalBatchAmount(BigDecimal totalBatchAmount) {
        this.totalBatchAmount = totalBatchAmount;
    }

    public LocalDateTime getBatchCreationTime() {
        return batchCreationTime;
    }

    public void setBatchCreationTime(LocalDateTime batchCreationTime) {
        this.batchCreationTime = batchCreationTime;
    }

    public UUID getSettlementId() {
        return settlementId;
    }

    public void setSettlementId(UUID settlementId) {
        this.settlementId = settlementId;
    }

    @Override
    public String toString() {
        return "Batch{" +
                "batchId=" + batchId +
                ", channel=" + channel +
                ", transactionCount=" + transactionCount +
                ", totalBatchAmount=" + totalBatchAmount +
                ", batchCreationTime=" + batchCreationTime +
                ", settlementId=" + settlementId +
                '}';
    }
}
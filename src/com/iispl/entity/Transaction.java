package com.iispl.entity;

import com.iispl.enums.ApprovalStatus;
import com.iispl.enums.BankName;
import com.iispl.enums.Channel;
import com.iispl.enums.CreditOrDebit;
import com.iispl.enums.TransactionStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Transaction {

    private UUID txnId;
    private UUID sourceId;

    private BankName fromBank;
    private BankName toBank;

    private BigDecimal amount;
    private Channel channel;
    private CreditOrDebit crdr;

    private TransactionStatus transactionStatus;
    private ApprovalStatus approvalStatus;

    private LocalDateTime txnTime;
    private UUID batchId;

    public Transaction() {
    }

    public Transaction(UUID txnId, UUID sourceId, BankName fromBank, BankName toBank,
                       BigDecimal amount, Channel channel, CreditOrDebit crdr,
                       TransactionStatus transactionStatus, ApprovalStatus approvalStatus,
                       LocalDateTime txnTime, UUID batchId) {
        this.txnId = txnId;
        this.sourceId = sourceId;
        this.fromBank = fromBank;
        this.toBank = toBank;
        this.amount = amount;
        this.channel = channel;
        this.crdr = crdr;
        this.transactionStatus = transactionStatus;
        this.approvalStatus = approvalStatus;
        this.txnTime = txnTime;
        this.batchId = batchId;
    }

    public UUID getTxnId() {
        return txnId;
    }

    public void setTxnId(UUID txnId) {
        this.txnId = txnId;
    }

    public UUID getSourceId() {
        return sourceId;
    }

    public void setSourceId(UUID sourceId) {
        this.sourceId = sourceId;
    }

    public BankName getFromBank() {
        return fromBank;
    }

    public void setFromBank(BankName fromBank) {
        this.fromBank = fromBank;
    }

    public BankName getToBank() {
        return toBank;
    }

    public void setToBank(BankName toBank) {
        this.toBank = toBank;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Channel getChannel() {
        return channel;
    }

    public void setChannel(Channel channel) {
        this.channel = channel;
    }

    public CreditOrDebit getCrdr() {
        return crdr;
    }

    public void setCrdr(CreditOrDebit crdr) {
        this.crdr = crdr;
    }

    public TransactionStatus getTransactionStatus() {
        return transactionStatus;
    }

    public void setTransactionStatus(TransactionStatus transactionStatus) {
        this.transactionStatus = transactionStatus;
    }

    public ApprovalStatus getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(ApprovalStatus approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public LocalDateTime getTxnTime() {
        return txnTime;
    }

    public void setTxnTime(LocalDateTime txnTime) {
        this.txnTime = txnTime;
    }

    public UUID getBatchId() {
        return batchId;
    }

    public void setBatchId(UUID batchId) {
        this.batchId = batchId;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "txnId=" + txnId +
                ", sourceId=" + sourceId +
                ", fromBank=" + fromBank +
                ", toBank=" + toBank +
                ", amount=" + amount +
                ", channel=" + channel +
                ", crdr=" + crdr +
                ", transactionStatus=" + transactionStatus +
                ", approvalStatus=" + approvalStatus +
                ", txnTime=" + txnTime +
                ", batchId=" + batchId +
                '}';
    }
}
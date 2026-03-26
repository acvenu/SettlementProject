package com.iispl.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

public class Settlement {

    private UUID settlementId;
    private Set<Batch> batches;
    private int batchCount;
    private BigDecimal netAmount;
    private LocalDateTime settlementTime;
    private String xmlReportPath;

    public Settlement() {
    }

    public Settlement(UUID settlementId, Set<Batch> batches, int batchCount,
                      BigDecimal netAmount, LocalDateTime settlementTime,
                      String xmlReportPath) {
        this.settlementId = settlementId;
        this.batches = batches;
        this.batchCount = batchCount;
        this.netAmount = netAmount;
        this.settlementTime = settlementTime;
        this.xmlReportPath = xmlReportPath;
    }

    public UUID getSettlementId() {
        return settlementId;
    }

    public void setSettlementId(UUID settlementId) {
        this.settlementId = settlementId;
    }

    public Set<Batch> getBatches() {
        return batches;
    }

    public void setBatches(Set<Batch> batches) {
        this.batches = batches;
    }

    public int getBatchCount() {
        return batchCount;
    }

    public void setBatchCount(int batchCount) {
        this.batchCount = batchCount;
    }

    public BigDecimal getNetAmount() {
        return netAmount;
    }

    public void setNetAmount(BigDecimal netAmount) {
        this.netAmount = netAmount;
    }

    public LocalDateTime getSettlementTime() {
        return settlementTime;
    }

    public void setSettlementTime(LocalDateTime settlementTime) {
        this.settlementTime = settlementTime;
    }

    public String getXmlReportPath() {
        return xmlReportPath;
    }

    public void setXmlReportPath(String xmlReportPath) {
        this.xmlReportPath = xmlReportPath;
    }

    @Override
    public String toString() {
        return "Settlement{" +
                "settlementId=" + settlementId +
                ", batchCount=" + batchCount +
                ", netAmount=" + netAmount +
                ", settlementTime=" + settlementTime +
                ", xmlReportPath='" + xmlReportPath + '\'' +
                '}';
    }
}
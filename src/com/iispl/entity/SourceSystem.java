package com.iispl.entity;

import java.time.LocalDateTime;
import java.util.UUID;

public class SourceSystem {

    private UUID sourceId;
    private String sourceName;
    private String filePath;
    private LocalDateTime processedAt;

    public SourceSystem() {
    }

    public SourceSystem(UUID sourceId, String sourceName, String filePath, LocalDateTime processedAt) {
        this.sourceId = sourceId;
        this.sourceName = sourceName;
        this.filePath = filePath;
        this.processedAt = processedAt;
    }

    public UUID getSourceId() {
        return sourceId;
    }

    public void setSourceId(UUID sourceId) {
        this.sourceId = sourceId;
    }

    public String getSourceName() {
        return sourceName;
    }

    public void setSourceName(String sourceName) {
        this.sourceName = sourceName;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public LocalDateTime getProcessedAt() {
        return processedAt;
    }

    public void setProcessedAt(LocalDateTime processedAt) {
        this.processedAt = processedAt;
    }

    @Override
    public String toString() {
        return "SourceSystem{" +
                "sourceId=" + sourceId +
                ", sourceName='" + sourceName + '\'' +
                ", filePath='" + filePath + '\'' +
                ", processedAt=" + processedAt +
                '}';
    }
}
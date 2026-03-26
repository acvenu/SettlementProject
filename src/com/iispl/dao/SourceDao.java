package com.iispl.dao;

import com.iispl.entity.SourceSystem;

import java.util.List;
import java.util.UUID;

public interface SourceDao {

    void saveSource(SourceSystem source);

    SourceSystem getSourceById(UUID sourceId);

    SourceSystem getSourceByName(String sourceName);

    List<SourceSystem> getAllSources();
}
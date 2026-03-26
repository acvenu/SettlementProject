package com.iispl.daoimpl;

import com.iispl.connectionpool.ConnectionPool;
import com.iispl.dao.SourceDao;
import com.iispl.entity.SourceSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import javax.sql.DataSource;

public class SourceDaoImpl implements SourceDao {

    private final DataSource ds = ConnectionPool.getDataSource();

    @Override
    public void saveSource(SourceSystem source) {
        String sql = "INSERT INTO sources (source_id, source_name, file_path, processed_at) VALUES (?, ?, ?, ?)";

        try (Connection c = ds.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setObject(1, source.getSourceId());
            p.setString(2, source.getSourceName());
            p.setString(3, source.getFilePath());
            p.setTimestamp(4, source.getProcessedAt() != null
                    ? java.sql.Timestamp.valueOf(source.getProcessedAt())
                    : null);

            p.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("Error saving source", e);
        }
    }

    @Override
    public SourceSystem getSourceById(UUID sourceId) {
        String sql = "SELECT * FROM sources WHERE source_id = ?";

        try (Connection c = ds.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setObject(1, sourceId);

            try (ResultSet r = p.executeQuery()) {
                if (r.next()) {
                    return mapRow(r);
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Error fetching source by id", e);
        }

        return null;
    }

    @Override
    public SourceSystem getSourceByName(String sourceName) {
        String sql = "SELECT * FROM sources WHERE source_name = ?";

        try (Connection c = ds.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, sourceName);

            try (ResultSet r = p.executeQuery()) {
                if (r.next()) {
                    return mapRow(r);
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Error fetching source by name", e);
        }

        return null;
    }

    @Override
    public List<SourceSystem> getAllSources() {
        String sql = "SELECT * FROM sources";
        List<SourceSystem> list = new ArrayList<>();

        try (Connection c = ds.getConnection();
             PreparedStatement p = c.prepareStatement(sql);
             ResultSet r = p.executeQuery()) {

            while (r.next()) {
                list.add(mapRow(r));
            }

        } catch (Exception e) {
            throw new RuntimeException("Error fetching all sources", e);
        }

        return list;
    }

    private SourceSystem mapRow(ResultSet r) throws Exception {
        SourceSystem s = new SourceSystem();
        s.setSourceId((UUID) r.getObject("source_id"));
        s.setSourceName(r.getString("source_name"));
        s.setFilePath(r.getString("file_path"));

        if (r.getTimestamp("processed_at") != null) {
            s.setProcessedAt(r.getTimestamp("processed_at").toLocalDateTime());
        }

        return s;
    }
}
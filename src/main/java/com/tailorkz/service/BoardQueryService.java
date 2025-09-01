package com.tailorkz.service;

import com.tailorkz.persistence.dao.BoardDAO;
import com.tailorkz.persistence.entity.BoardEntity;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Optional;

public class BoardQueryService {
    private final Connection connection;

    public BoardQueryService(Connection connection) {
        this.connection = connection;
    }

    public Optional<BoardEntity> findById(Long id) throws SQLException {
        return new BoardDAO(connection).findById(id);
    }
}
package com.tailorkz.service;

import com.tailorkz.persistence.dao.BoardColumnDAO;
import com.tailorkz.persistence.dao.BoardDAO;
import com.tailorkz.persistence.entity.BoardEntity;
import java.sql.Connection;
import java.sql.SQLException;

public class BoardService {
    private final Connection connection;

    public BoardService(Connection connection) {
        this.connection = connection;
    }

    public void insert(BoardEntity entity) throws SQLException {
        var boardDAO = new BoardDAO(connection);
        var boardColumnDAO = new BoardColumnDAO(connection);
        try {
            boardDAO.insert(entity);
            for (var column : entity.getBoardColumns()) {
                column.setBoard(entity);
                boardColumnDAO.insert(column);
            }
            connection.commit();
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        }
    }

    public boolean delete(Long id) throws SQLException {
        var dao = new BoardDAO(connection);
        try {
            if (!dao.exists(id)) {
                return false;
            }
            dao.delete(id);
            connection.commit();
            return true;
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        }
    }
}
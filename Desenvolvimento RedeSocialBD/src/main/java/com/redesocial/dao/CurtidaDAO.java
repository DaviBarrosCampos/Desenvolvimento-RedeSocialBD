package com.redesocial.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.redesocial.DBConnection;
import com.redesocial.model.Curtida;

public class CurtidaDAO {
    public Curtida create(Curtida curtida) throws SQLException {
        String sql = "INSERT INTO Curtida (data_curtida, id_usuario, id_publicacao) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setTimestamp(1, Timestamp.valueOf(curtida.getDataCurtida()));
            stmt.setInt(2, curtida.getIdUsuario());
            stmt.setInt(3, curtida.getIdPublicacao());
            stmt.executeUpdate();
            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) {
                    curtida.setId(keys.getInt(1));
                }
            }
        }
        return curtida;
    }

    public List<Curtida> findAll() throws SQLException {
        String sql = "SELECT id_curtida, data_curtida, id_usuario, id_publicacao FROM Curtida";
        List<Curtida> curtidas = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                curtidas.add(mapRow(rs));
            }
        }
        return curtidas;
    }

    public Curtida findById(int id) throws SQLException {
        String sql = "SELECT id_curtida, data_curtida, id_usuario, id_publicacao FROM Curtida WHERE id_curtida = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    public boolean update(Curtida curtida) throws SQLException {
        throw new UnsupportedOperationException("Atualizar curtida não é permitido.");
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM Curtida WHERE id_curtida = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    private Curtida mapRow(ResultSet rs) throws SQLException {
        return new Curtida(
                rs.getInt("id_curtida"),
                rs.getTimestamp("data_curtida").toLocalDateTime(),
                rs.getInt("id_usuario"),
                rs.getInt("id_publicacao")
        );
    }
}

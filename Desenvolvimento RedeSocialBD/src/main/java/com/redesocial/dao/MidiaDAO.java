package com.redesocial.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.redesocial.DBConnection;
import com.redesocial.model.Midia;

public class MidiaDAO {
    public Midia create(Midia midia) throws SQLException {
        String sql = "INSERT INTO Midia (tipo, url_arquivo, id_publicacao) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, midia.getTipo());
            stmt.setString(2, midia.getUrlArquivo());
            stmt.setInt(3, midia.getIdPublicacao());
            stmt.executeUpdate();
            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) {
                    midia.setId(keys.getInt(1));
                }
            }
        }
        return midia;
    }

    public List<Midia> findAll() throws SQLException {
        String sql = "SELECT id_midia, tipo, url_arquivo, id_publicacao FROM Midia";
        List<Midia> midias = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                midias.add(mapRow(rs));
            }
        }
        return midias;
    }

    public Midia findById(int id) throws SQLException {
        String sql = "SELECT id_midia, tipo, url_arquivo, id_publicacao FROM Midia WHERE id_midia = ?";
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

    public boolean update(Midia midia) throws SQLException {
        String sql = "UPDATE Midia SET tipo = ?, url_arquivo = ? WHERE id_midia = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, midia.getTipo());
            stmt.setString(2, midia.getUrlArquivo());
            stmt.setInt(3, midia.getId());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM Midia WHERE id_midia = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    private Midia mapRow(ResultSet rs) throws SQLException {
        return new Midia(
                rs.getInt("id_midia"),
                rs.getString("tipo"),
                rs.getString("url_arquivo"),
                rs.getInt("id_publicacao")
        );
    }
}

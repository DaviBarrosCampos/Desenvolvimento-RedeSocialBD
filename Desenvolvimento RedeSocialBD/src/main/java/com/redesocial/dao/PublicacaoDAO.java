package com.redesocial.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

import com.redesocial.DBConnection;
import com.redesocial.model.Publicacao;

public class PublicacaoDAO {
    public Publicacao create(Publicacao publicacao) throws SQLException {
        String sql = "INSERT INTO Publicacao (legenda, data_publicacao, tipo, localizacao, id_usuario) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, publicacao.getLegenda());
            stmt.setTimestamp(2, Timestamp.valueOf(publicacao.getDataPublicacao()));
            stmt.setString(3, publicacao.getTipo());
            stmt.setString(4, publicacao.getLocalizacao());
            stmt.setInt(5, publicacao.getIdUsuario());
            stmt.executeUpdate();
            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) {
                    publicacao.setId(keys.getInt(1));
                }
            }
        }
        return publicacao;
    }

    public List<Publicacao> findAll() throws SQLException {
        String sql = "SELECT id_publicacao, legenda, data_publicacao, tipo, localizacao, id_usuario FROM Publicacao";
        List<Publicacao> publicacoes = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                publicacoes.add(mapRow(rs));
            }
        }
        return publicacoes;
    }

    public Publicacao findById(int id) throws SQLException {
        String sql = "SELECT id_publicacao, legenda, data_publicacao, tipo, localizacao, id_usuario FROM Publicacao WHERE id_publicacao = ?";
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

    public boolean update(Publicacao publicacao) throws SQLException {
        // Only legenda, tipo and localizacao are updatable. data_publicacao is set to current timestamp automatically.
        String sql = "UPDATE Publicacao SET legenda = ?, data_publicacao = CURRENT_TIMESTAMP, tipo = ?, localizacao = ? WHERE id_publicacao = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, publicacao.getLegenda());
            stmt.setString(2, publicacao.getTipo());
            stmt.setString(3, publicacao.getLocalizacao());
            stmt.setInt(4, publicacao.getId());
            int updated = stmt.executeUpdate();
            if (updated > 0) {
                publicacao.setDataPublicacao(LocalDateTime.now(ZoneId.of("America/Sao_Paulo")));
                return true;
            }
            return false;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM Publicacao WHERE id_publicacao = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    private Publicacao mapRow(ResultSet rs) throws SQLException {
        return new Publicacao(
                rs.getInt("id_publicacao"),
                rs.getString("legenda"),
                rs.getTimestamp("data_publicacao").toLocalDateTime(),
                rs.getString("tipo"),
                rs.getString("localizacao"),
                rs.getInt("id_usuario")
        );
    }
}

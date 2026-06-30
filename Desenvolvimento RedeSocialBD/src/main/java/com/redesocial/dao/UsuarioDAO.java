package com.redesocial.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.redesocial.DBConnection;
import com.redesocial.model.Usuario;

public class UsuarioDAO {
    public Usuario create(Usuario usuario) throws SQLException {
        String sql = "INSERT INTO Usuario (nome, email, username, senha, foto_perfil, bio, data_cadastro) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getUsername());
            stmt.setString(4, usuario.getSenha());
            stmt.setString(5, usuario.getFotoPerfil());
            stmt.setString(6, usuario.getBio());
            stmt.setDate(7, Date.valueOf(usuario.getDataCadastro()));
            stmt.executeUpdate();

            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) {
                    usuario.setId(keys.getInt(1));
                }
            }
        }
        return usuario;
    }

    public List<Usuario> findAll() throws SQLException {
        String sql = "SELECT id_usuario, nome, email, username, senha, foto_perfil, bio, data_cadastro FROM Usuario";
        List<Usuario> usuarios = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                usuarios.add(mapRow(rs));
            }
        }
        return usuarios;
    }

    public Usuario findById(int id) throws SQLException {
        String sql = "SELECT id_usuario, nome, email, username, senha, foto_perfil, bio, data_cadastro FROM Usuario WHERE id_usuario = ?";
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

    public boolean update(Usuario usuario) throws SQLException {
        String sql = "UPDATE Usuario SET nome = ?, email = ?, username = ?, senha = ?, foto_perfil = ?, bio = ? WHERE id_usuario = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getUsername());
            stmt.setString(4, usuario.getSenha());
            stmt.setString(5, usuario.getFotoPerfil());
            stmt.setString(6, usuario.getBio());
            stmt.setInt(7, usuario.getId());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM Usuario WHERE id_usuario = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Delete a user and its dependent records in a single transaction.
     * Deletes records in Comentarios, Curtida (by user), Mensagem (sent/received) and Segue,
     * then deletes the user. Uses explicit deletes to avoid FK constraint errors.
     */
    public boolean deleteCascade(int userId) throws SQLException {
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement p1 = conn.prepareStatement("DELETE FROM Comentarios WHERE id_usuario = ?");
                 PreparedStatement p2 = conn.prepareStatement("DELETE FROM Curtida WHERE id_usuario = ?");
                 PreparedStatement p3 = conn.prepareStatement("DELETE FROM Mensagem WHERE id_remetente = ? OR id_destinatario = ?");
                 PreparedStatement p4 = conn.prepareStatement("DELETE FROM Segue WHERE id_seguido = ? OR id_seguidor = ?");
                 PreparedStatement p5 = conn.prepareStatement("DELETE FROM Usuario WHERE id_usuario = ?")) {

                p1.setInt(1, userId); p1.executeUpdate();
                p2.setInt(1, userId); p2.executeUpdate();
                p3.setInt(1, userId); p3.setInt(2, userId); p3.executeUpdate();
                p4.setInt(1, userId); p4.setInt(2, userId); p4.executeUpdate();

                p5.setInt(1, userId);
                int affected = p5.executeUpdate();

                conn.commit();
                return affected > 0;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    private Usuario mapRow(ResultSet rs) throws SQLException {
        return new Usuario(
                rs.getInt("id_usuario"),
                rs.getString("nome"),
                rs.getString("email"),
                rs.getString("username"),
                rs.getString("senha"),
                rs.getString("foto_perfil"),
                rs.getString("bio"),
                rs.getDate("data_cadastro").toLocalDate()
        );
    }
}

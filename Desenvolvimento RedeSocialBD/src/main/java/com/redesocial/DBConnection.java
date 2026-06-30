package com.redesocial;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Use a timezone ID compatible with the JDBC driver. If your MySQL server uses a different
    // timezone, replace "America/Sao_Paulo" with the appropriate zone (e.g. UTC).
    private static final String URL = "jdbc:mysql://localhost:3306/RedeSocialBD1?useSSL=false&useLegacyDatetimeCode=false&serverTimezone=America/Sao_Paulo";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

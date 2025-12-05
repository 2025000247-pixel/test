package org.aranoua.data;

import java.sql.*;
import java.util.*;

public class DatabaseManager {
    private static final String URL = "jdbc:sqlite:monitoramento_samsung.db";

    public static void inicializarBanco() {
        // Cria tabela se não existir
        String sql = "CREATE TABLE IF NOT EXISTS resultados (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "teste TEXT," +
                "status TEXT," +
                "mensagem_erro TEXT," +
                "duracao_ms INTEGER," +
                "data_execucao TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";

        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public static void salvarResultado(String teste, String status, String erro, long duracao) {
        String sql = "INSERT INTO resultados(teste, status, mensagem_erro, duracao_ms) VALUES(?,?,?,?)";

        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, teste);
            pstmt.setString(2, status);
            pstmt.setString(3, erro);
            pstmt.setLong(4, duracao);
            pstmt.executeUpdate();
            System.out.println(">>> Resultado salvo no DB: " + teste + " [" + status + "]");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // Busca dados para o Dashboard
    public static List<Map<String, Object>> buscarUltimosResultados() {
        List<Map<String, Object>> lista = new ArrayList<>();
        String sql = "SELECT * FROM resultados ORDER BY id DESC LIMIT 50";

        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();
                map.put("teste", rs.getString("teste"));
                map.put("status", rs.getString("status"));
                map.put("duracao", rs.getLong("duracao_ms"));
                map.put("data", rs.getString("data_execucao"));
                lista.add(map);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }
}
package org.aranoua.dashboard;

import io.javalin.Javalin;
import com.google.gson.Gson;
import org.aranoua.data.DatabaseManager;

public class DashboardServer {
    public static void main(String[] args) {
        // Inicia o servidor na porta 7000
        Javalin app = Javalin.create(config -> {
            config.staticFiles.add("/public");
        }).start(7000);

        // API para o Frontend pegar os dados
        app.get("/api/metricas", ctx -> {
            var dados = DatabaseManager.buscarUltimosResultados();
            ctx.result(new Gson().toJson(dados));
        });

        System.out.println("DASHBOARD ONLINE EM: http://localhost:7000/dashboard.html");
    }
}
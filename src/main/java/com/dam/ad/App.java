package com.dam.ad;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class App {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/biblioteca_ad";
        String user = "postgres";
        String password = "caracoles";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("¡Conexión exitosa a la base de datos!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

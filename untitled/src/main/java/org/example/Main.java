package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;


public class Main {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/essaiedb";
        String user = "postgres";
        String password = "Marinah3321";

        try {
            Connection connexion = DriverManager.getConnection(url, user, password);

            System.out.println("Connecté !");

            String sql = "INSERT INTO student(firstname, lastname) VALUES ('?', '?')";
            PreparedStatement statement = connexion.prepareStatement(sql);
            statement.setString(1, "RAKOTO");
            statement.setString(2, "Josefa");
            statement.executeUpdate();
            System.out.println("Etudiant ajouté !");
            connexion.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
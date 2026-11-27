package br.edu.poo.m0030.database;

import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final Dotenv dotenv = Dotenv.load();

    private static final String URL = dotenv.get("DB_URL");
    private static final String USUARIO = dotenv.get("DB_USER");
    private static final String SENHA = dotenv.get("DB_PASSWORD");

    public static Connection conectar() {
        try {
            Connection conexao = DriverManager.getConnection(URL, USUARIO, SENHA);

            System.out.println("Conexão com o banco realizada com sucesso!");

            return conexao;

        } catch (SQLException erro) {
            System.out.println("Erro ao conectar: " + erro.getMessage());
            return null;
        }
    }
}
package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

	private static final String URL = "jdbc:mariadb://localhost:3306/pets";
    private static final String USUARIO = "root";
    private static final String SENHA = "1234";

    public static Connection conectar() {

        Connection conexao = null;

        try {
            conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return conexao;
    }
}
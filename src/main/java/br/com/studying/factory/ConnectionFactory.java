package br.com.studying.factory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    private static final String URL = "jdbc:oracle:thin:@//xxx.xxx.x.xxx:xxxx/xepdb1";

    private static final String USUARIO = "xxxxxx";

    private static final String SENHA = "xxxxxx";


    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}

package br.com.studying;

import br.com.studying.factory.ConnectionFactory;

import java.sql.Connection;
import java.sql.SQLException;


public class App 
{
    public static void main( String[] args )
    {

        try {
            Connection conexao = ConnectionFactory.getConnection();
            System.out.println("Conexão realizada com sucesso!");
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
}

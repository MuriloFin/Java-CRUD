package br.com.studying.view;

import br.com.studying.dao.ProdutoDao;
import br.com.studying.factory.ConnectionFactory;
import br.com.studying.model.Produto;

import java.sql.Connection;
import java.sql.SQLException;

public class CadastroProdutoView {

    public static void main(String[] args) {

        try {
            ProdutoDao dao = new ProdutoDao();
            Produto produto = new Produto("Calça Jeans", "Calça Jeans Azul", 50.0, 100);
            dao.cadastrar(produto);
            System.out.println("Produto Cadastrado com Sucesso!");
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }


    }






}


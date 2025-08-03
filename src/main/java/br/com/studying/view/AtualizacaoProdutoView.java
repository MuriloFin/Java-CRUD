package br.com.studying.view;
import br.com.studying.dao.ProdutoDao;
import br.com.studying.exception.EntidadeNaoEncontradaException;
import br.com.studying.factory.ConnectionFactory;
import br.com.studying.model.Produto;

import java.sql.Connection;
import java.sql.SQLException;



public class AtualizacaoProdutoView {
    public static void main(String[] args) {
        try{
            ProdutoDao dao = new ProdutoDao();
            Produto produto = dao.pesquisar(1);
            produto.setNome("Camisa Social");
            produto.setDescricao("Uma Camisa Social Preta");
            produto.setValor(279.00);
            produto.setEstoque(8);
            dao.atualizar(produto);
            System.out.println("Produto Atualizado!");
        } catch (SQLException e){
            System.err.println(e.getMessage());
        } catch (EntidadeNaoEncontradaException e){
            System.err.println("Produto Não Encontrado!");
        }

    }
}

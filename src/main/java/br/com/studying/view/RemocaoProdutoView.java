package br.com.studying.view;

import br.com.studying.dao.ProdutoDao;
import br.com.studying.exception.EntidadeNaoEncontradaException;
import br.com.studying.model.Produto;
import br.com.studying.model.Produto;
import java.sql.SQLException;


public class RemocaoProdutoView {
    public static void main(String[] args) {
        try{
            ProdutoDao dao = new ProdutoDao();
            dao.remover(3);
            System.out.println("Produto Removido com Sucesso!");
        } catch (SQLException e){
            System.err.println(e.getMessage());
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("Produto Não Encontrado!");
        }
    }
}

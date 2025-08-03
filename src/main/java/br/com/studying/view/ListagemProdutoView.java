package br.com.studying.view;

import br.com.studying.dao.ProdutoDao;
import br.com.studying.model.Produto;
import br.com.studying.model.Produto;
import java.sql.SQLException;

import java.util.List;

public class ListagemProdutoView {
    public static void main(String[] args) {
        try{
            ProdutoDao dao = new ProdutoDao();
            List<Produto> produtos = dao.listar();
            for (Produto produto : produtos) {
                System.out.println(produto.getCodigo() + " " + produto.getNome() + ", " + produto.getDescricao() + " " + produto.getEstoque() + " " + "R$" + produto.getValor());
            }
        }
        catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
}

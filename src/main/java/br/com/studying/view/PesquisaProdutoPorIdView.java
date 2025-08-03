package br.com.studying.view;
import br.com.studying.dao.ProdutoDao;
import br.com.studying.exception.EntidadeNaoEncontradaException;
import br.com.studying.model.Produto;
import java.sql.SQLException;

public class PesquisaProdutoPorIdView {


    public static void main(String[] args) {
        try {
            ProdutoDao dao = new ProdutoDao();
            Produto produto = dao.pesquisar(2);
            System.out.println(produto.getCodigo()+ " " + produto.getNome()+ ", " + produto.getDescricao() + " ");
            System.out.println("R$ " + produto.getValor() + ", " + produto.getEstoque());
        } catch (SQLException e){
            System.err.println(e.getMessage());
        } catch (EntidadeNaoEncontradaException e) {
            System.err.println("Código Não Existe na Tabela!");
        }
    }




}

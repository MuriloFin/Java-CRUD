package br.com.studying.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.studying.exception.EntidadeNaoEncontradaException;
import br.com.studying.factory.ConnectionFactory;
import br.com.studying.model.Produto;


public class ProdutoDao {

    private Connection conexao;

    public ProdutoDao() throws SQLException{
        this.conexao = ConnectionFactory.getConnection();
    }

    public void cadastrar(Produto produto) throws SQLException{

        String sql = "INSERT INTO tb_produto " +
                "(cd_produto, nm_produto, ds_produto, vl_produto, nr_estoque) " +
                "VALUES (seq_produto.nextval, ?, ?, ?, ?)";

        PreparedStatement stmt = conexao.prepareStatement(sql);

        stmt.setString(1, produto.getNome());
        stmt.setString(2, produto.getDescricao());
        stmt.setDouble(3, produto.getValor());
        stmt.setInt(4, produto.getEstoque());

        stmt.executeUpdate();
        stmt.close();
    }


    public Produto pesquisar(long codigo) throws SQLException, EntidadeNaoEncontradaException {
        PreparedStatement stm = conexao.prepareStatement("SELECT * FROM tb_produto WHERE cd_produto = ?");
        stm.setLong(1, codigo);
        ResultSet result = stm.executeQuery();
        if (!result.next())
            throw new EntidadeNaoEncontradaException(("Produto Não Encontrado!"));
        Long id = result.getLong("cd_produto");
        String nome = result.getNString("nm_produto");
        String descricao = result.getString("ds_produto");
        double valor = result.getDouble("vl_produto");
        int estoque = result.getInt("nr_estoque");
        return new Produto(id, nome, descricao, valor, estoque);
    }


    public List<Produto> listar() throws SQLException{
        PreparedStatement stm = conexao.prepareStatement("SELECT * FROM tb_produto");
        ResultSet result = stm.executeQuery();
        List<Produto> lista = new ArrayList<>();
        while (result.next()){
            Long id = result.getLong("cd_produto");
            String nome = result.getString("nm_produto");
            String descricao = result.getString("ds_produto");
            double valor = result.getDouble("vl_produto");
            int estoque = result.getInt("nr_estoque");
            lista.add(new Produto (id, nome, descricao, valor, estoque));
        }
        return lista;
    }

    public void atualizar(Produto produto) throws SQLException{
        PreparedStatement stm = conexao.prepareStatement("UPDATE tb_produto SET nm_produto = ?, ds_produto = ?, vl_produto = ?, nr_estoque = ? WHERE cd_produto = ?");
        stm.setString(1, produto.getNome());
        stm.setString(2, produto.getDescricao());
        stm.setDouble(3, produto.getValor());
        stm.setInt(4, produto.getEstoque());
        stm.setLong(5, produto.getCodigo());
        stm.executeUpdate();
    }



    public void remover(long codigo) throws SQLException, EntidadeNaoEncontradaException{
        PreparedStatement stm = conexao.prepareStatement("DELETE FROM tb_produto WHERE cd_produto = ?");
        stm.setLong(1, codigo);
        int linha = stm.executeUpdate();
        if (linha == 0){
            throw new EntidadeNaoEncontradaException("Produto não encontrado para ser removido!");
        }
    }


}

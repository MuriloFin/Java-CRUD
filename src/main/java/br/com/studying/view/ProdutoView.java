package br.com.studying.view;

import br.com.studying.dao.ProdutoDao;
import java.sql.SQLException;
import br.com.studying.model.Produto;
import br.com.studying.exception.EntidadeNaoEncontradaException;
import java.util.List;
import java.util.Scanner;


public class ProdutoView {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProdutoDao dao;
        System.out.println("Bem vindo ao Murilo Store");

        try{
            dao = new ProdutoDao();
            int escolha;
            do{
                System.out.println("Escolha uma opção:" +
                                "\n1- Cadastrar " +
                                "\n2- Pesquisar Por Código" +
                                "\n3- Listar" +
                                "\n4- Atualizar" +
                                "\n5- Remover" +
                                "\n0- Sair"
                );

                escolha = sc.nextInt();
                switch (escolha) {
                    case 1:
                        cadastrar(sc, dao);
                        break;
                    case 2:
                        pesquisarProduto(sc, dao);
                        break;
                    case 3:
                        listar(dao);
                        break;
                    case 4:
                        atualizar(sc, dao);
                        break;
                    case 5:
                        removerProduto(sc, dao);
                        break;
                    case 0:
                        System.out.println("Saindo!");
                        break;
                    default:
                        System.out.println("Opção inválida! Tente novamente.");
                }
            } while (escolha != 0);
        } catch (SQLException e){
            System.err.println(e.getMessage());
        }
    }
    private static void cadastrar(Scanner sc, ProdutoDao dao) {
        System.out.println("Digite o nome do Produto: ");
        String nome = sc.next() + sc.nextLine();
        System.out.println("Digite a Descrição do Produto: ");
        String descricao = sc.next() + sc.nextLine();
        System.out.println("Digite o Valor do Produto: ");
        double valor = sc.nextDouble();
        System.out.println("Digite a quantidade em Estoque: ");
        int estoque = sc.nextInt();
        Produto novoProduto = new Produto(nome, descricao, valor, estoque);
        try{
            dao.cadastrar(novoProduto);
            System.out.println("Produto Cadastrado com Sucesso!");
        } catch(SQLException e){
            System.err.println(e.getMessage());
        }
    }

    private static void pesquisarProduto(Scanner sc, ProdutoDao dao){
        System.out.println("Digite o Código do Produto: ");
        long codigo = sc.nextLong();
        try{
            Produto produto = dao.pesquisar(codigo);
            System.out.println("Produto encontrado: ");
            System.out.println(produto.getCodigo() + " - " + produto.getNome() + ", " + produto.getDescricao() + ", R$" + produto.getValor() + " - Estoque: " + produto.getEstoque());
        } catch(SQLException | EntidadeNaoEncontradaException e){
            System.err.println(e.getMessage());
        }
    }

    private static void listar (ProdutoDao dao){
        try{
            List<Produto> produtos = dao.listar();
            System.out.println("Lista de produtos: ");
            for (Produto produto : produtos) {
                System.out.println(produto.getCodigo() + " - " + produto.getNome() + ", " + produto.getDescricao() + ", R$" + produto.getValor() + " - Estoque: " + produto.getEstoque());
            }
        }catch (SQLException e){
            System.err.println(e.getMessage());
        }
    }

    private static void atualizar (Scanner sc, ProdutoDao dao){
        System.out.println("Digite o código do produto que deseja atualizar: ");
        long codigo = sc.nextLong();
        try{
            Produto produto = dao.pesquisar(codigo);
            System.out.println("Digite o novo nome do Produto: ");
            String nome = sc.next() + sc.nextLine();
            System.out.println("Digite a nova Descrição do Produto: ");
            String descricao = sc.next() + sc.nextLine();
            System.out.println("Digite o novo Valor do Produto: ");
            double valor = sc.nextDouble();
            System.out.println("Digite a nova quantidade em Estoque: ");
            int estoque = sc.nextInt();
            produto.setNome(nome);
            produto.setDescricao(descricao);
            produto.setValor(valor);
            produto.setEstoque(estoque);
            dao.atualizar(produto);
            System.out.println("Produto Atualizado Com Sucesso!");
        }catch(SQLException | EntidadeNaoEncontradaException e){
            System.err.println(e.getMessage());
        }
    }

    private static void removerProduto(Scanner sc, ProdutoDao dao){
        System.out.println("Digite o nome do produto a ser Removido: ");
        long codigo = sc.nextLong();
        try{
            dao.remover(codigo);
            System.out.println("Produto Removido com Sucesso!");
        }catch(SQLException | EntidadeNaoEncontradaException e){
            System.err.println(e.getMessage());
        }
    }
}

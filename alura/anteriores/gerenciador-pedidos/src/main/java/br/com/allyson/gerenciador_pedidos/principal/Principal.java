package br.com.allyson.gerenciador_pedidos.principal;

import br.com.allyson.gerenciador_pedidos.model.Categoria;
import br.com.allyson.gerenciador_pedidos.model.Pedido;
import br.com.allyson.gerenciador_pedidos.model.Produto;
import br.com.allyson.gerenciador_pedidos.repositories.CategoriaRepository;
import br.com.allyson.gerenciador_pedidos.repositories.PedidoRepository;
import br.com.allyson.gerenciador_pedidos.repositories.ProdutoRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {
    private CategoriaRepository categoriaRepository;
    private PedidoRepository pedidoRepository;
    private ProdutoRepository produtoRepository;

    Scanner scanner = new Scanner(System.in);

    public Principal(CategoriaRepository categoriaRepository, PedidoRepository pedidoRepository, ProdutoRepository produtoRepository) {
        this.categoriaRepository = categoriaRepository;
        this.pedidoRepository = pedidoRepository;
        this.produtoRepository = produtoRepository;
    }

    public void exibeMenu(){
        Categoria categoriaEletronicos = new Categoria("Eletrônicos");
        Categoria categoriaLivros = new Categoria("Livros");

        Produto produto1 = new Produto("Notebook", 3500.0, categoriaEletronicos);
        Produto produto2 = new Produto("Smartphone", 2500.0, categoriaEletronicos);
        Produto produto3 = new Produto("Livro de Java", 100.0, categoriaLivros);
        Produto produto4 = new Produto("Livro de Spring Boot", 150.0, categoriaLivros);

        categoriaEletronicos.setProdutos(List.of(produto1, produto2));
        categoriaLivros.setProdutos(List.of(produto3, produto4));

        categoriaRepository.saveAll(List.of(categoriaEletronicos, categoriaLivros));
    }
}

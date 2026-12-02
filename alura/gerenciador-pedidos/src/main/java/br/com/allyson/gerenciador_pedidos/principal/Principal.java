package br.com.allyson.gerenciador_pedidos.principal;

import br.com.allyson.gerenciador_pedidos.model.Categoria;
import br.com.allyson.gerenciador_pedidos.model.Pedido;
import br.com.allyson.gerenciador_pedidos.model.Produto;
import br.com.allyson.gerenciador_pedidos.repositories.CategoriaRepository;
import br.com.allyson.gerenciador_pedidos.repositories.PedidoRepository;
import br.com.allyson.gerenciador_pedidos.repositories.ProdutoRepository;

import java.time.LocalDate;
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
        System.out.println("Crie seu pedido, passe o nome do produto");
        String nome = scanner.nextLine();
        System.out.println("Agora o preco");
        Double preco = scanner.nextDouble();

        Produto produto = new Produto(nome,preco);
        produtoRepository.save(produto);

        LocalDate data = LocalDate.now();
        Pedido pedido = new Pedido(data);
        pedidoRepository.save(pedido);

        String categoriaNome = "hamburgi";
        Categoria categoria = new Categoria(categoriaNome);
        categoriaRepository.save(categoria);
    }
}

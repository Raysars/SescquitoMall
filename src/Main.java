import java.util.List;

public class main {
    public static void main(String[] args){


        Produto produtoLimpeza = new Produto("OMO PURO CUIDADO", 39.90,1);
        Produto produtoAlimenticio = new Produto("Friboi carne moida", 19.90,1);

        Estoque estoque = new Estoque();

        estoque.cadastrarProduto(produtoLimpeza);
        estoque.cadastrarProduto(produtoAlimenticio);

        estoque.listarProdutos();

    }
}


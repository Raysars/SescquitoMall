import java.util.ArrayList;
import java.util.List;

public class Estoque {
    List<Produto> listaProdutos;

    public Estoque() {
        this.listaProdutos = new ArrayList<>();
    }

    public void cadastrarProduto(Produto produto){
        listaProdutos.add(produto);
    }

    public void listarProdutos()
    {
        for (Produto p : listaProdutos)
        {
            System.out.println("Produto:" + p.getNomeProduto());
            System.out.println("Preço:" + p.getPrecoProduto());
            System.out.println("Id:" + p.getIdProduto());
            System.out.println("Quantidade:" + p.getQuantidadeProduto());
            System.out.println("------------------------------");
        }
    }

    public boolean existeEmEstoque(Produto produto)
    {
        // verificar se o produto existe no estoque, ok?
        return true;
    }

    public int renovarEstoque(){
        //vai gastar dinheiro do caixa e gerar saida na classe saldo
        return 0;
    }

    public boolean verificarDisponibilidade( boolean disponivel){
        if (disponivel){
            return true;
        } if (!disponivel){
            return false;
        } else {
            System.out.println("Produto não encontrado!");
        }
        return disponivel;
    }
}

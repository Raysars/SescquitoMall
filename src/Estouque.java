import java.util.ArrayList;
import java.util.List;

public class Estouque {

    List<Produto> listaProdutos;
    private int quantidadeProdutos;

    public Estouque(List<Produto> listaProdutos) {
        this.listaProdutos = new ArrayList<>();
    }

    private void cadastrarProdutosUnitarios(int idProduto, String nomeProduto, double precoProduto){
        //Criar um novo produto e adiciona-lo a lista
    }

    private void cadastrarLoteDeProdutos(int idProduto, String nomeProduto, double precoProduto){
        //Aqui irei usar um for para cadastrar vários produtos de uma vez
    }

    public int listarProdutos(){
        //usar o métodos size na lista de produtos
        return 0;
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

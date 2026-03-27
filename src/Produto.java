public class Produto {

    private int idProduto;
    private String nomeProduto;
    private double precoProduto;
    private int quantidadeProduto;
    private boolean disponivel;
    private static int contadorId= 1;


// Usando o static no contador valor não reseta porque ele está guardado na "memória da classe",
// que permanece viva enquanto o programa estiver rodando, independentemente de quantos objetos você crie.


    public Produto(String nomeProduto, double precoProduto, int quantidadeProduto) {
        this.idProduto = contadorId++;
        this.nomeProduto = nomeProduto;
        this.precoProduto = precoProduto;
        this.quantidadeProduto = quantidadeProduto;



    }

    public int getIdProduto() {
        return idProduto;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public double getPrecoProduto() {
        return precoProduto;
    }

    public int getQuantidadeProduto() {
        return quantidadeProduto;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "idProduto=" + idProduto +
                ", nomeProduto='" + nomeProduto + '\'' +
                ", precoProduto=" + precoProduto +
                ", quantidadeProduto=" + quantidadeProduto +
                ", disponivel=" + disponivel +

                '}';
    }
}

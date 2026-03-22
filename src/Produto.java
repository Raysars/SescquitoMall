public class Produto {

    private int idProduto;
    private String nomeProduto;
    private double precoProduto;
    private boolean disponivel;

    public Produto(int idProduto, String nomeProduto, double precoProduto, boolean disponivel) {
        this.idProduto = idProduto;
        this.nomeProduto = nomeProduto;
        this.precoProduto = precoProduto;
        this.disponivel = true;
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

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }


}

import java.time.LocalDate;

public class Venda {

    private int idVenda;
    private int quantidadeVendida;
    private LocalDate dataVenda;
    private double valorTotalVenda;


    // o construtor tem sempre o nome da classe

  /*  public Venda(Estoque estoque)
    {
        var existeEmEstoque = estoque.existeEmEstoque();

        if (!existeEmEstoque)
        {
            throw new Exception();
        }
    }*/

    public int getIdVenda() {
        return idVenda;
    }

    public LocalDate getDataVenda() {
        return dataVenda;
    }

    public boolean autorizarVenda(boolean disponivel){
        return disponivel;
    }

    public void registrarEntrada(){
        //estabelecer relação com a classe saldo
    }

    public void registrarSaida(){
        //estabelecer relação com a classe saldo
    }

    public void consultarHistoicoVendas(LocalDate dataVenda){}
}

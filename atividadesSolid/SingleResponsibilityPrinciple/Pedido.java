package SingleResponsibilityPrinciple;

public class Pedido {
    private String nomeProduto;
    private String nomeCliente;
    private double valor;

    public Pedido(String nomeProduto, String nomeCliente, double valor) {
        this.nomeProduto = nomeProduto;
        this.nomeCliente = nomeCliente;
        this.valor = valor;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    

}

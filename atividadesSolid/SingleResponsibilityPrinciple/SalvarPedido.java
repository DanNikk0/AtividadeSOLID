package SingleResponsibilityPrinciple;

public class SalvarPedido {
    public void salvar(Pedido pedido) {
        System.out.println("--------------------" + "\nPedido salvo: " + "\n--------------------"
                + "\nDados do pedido: " + "\nProduto: " + pedido.getNomeProduto() + "\nCliente: "
                + pedido.getNomeCliente() + "\nValor: R$" + pedido.getValor() + " reais.");
    }
}

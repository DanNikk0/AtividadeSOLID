package SingleResponsibilityPrinciple;

public class VisualizarPedido {
    public void visualizar(Pedido pedido) {
        System.out.println("--------------------");
        System.out.println("Visualização pedido:");
        System.out.println("--------------------");
        System.out.println("Produto: " + pedido.getNomeProduto());
        System.out.println("Cliente: " + pedido.getNomeCliente());
        System.out.println("Valor: " + pedido.getValor() + " reais.");
    }
}

package SingleResponsibilityPrinciple;
public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido("X_burger", "Joao", 35.00);
        VisualizarPedido visualizarPedido = new VisualizarPedido();
        SalvarPedido salvarPedido = new SalvarPedido();
        salvarPedido.salvar(pedido);
        visualizarPedido.visualizar(pedido);
    }
}

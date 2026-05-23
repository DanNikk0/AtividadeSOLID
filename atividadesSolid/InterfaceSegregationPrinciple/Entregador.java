package InterfaceSegregationPrinciple;

public class Entregador implements InterfaceEntregador {
    @Override
    public void gerenciarEntrega() {
        System.out.println("A entrega foi realizada pelo entregador com sucesso.");
    }
}

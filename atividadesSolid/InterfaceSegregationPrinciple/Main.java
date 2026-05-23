package InterfaceSegregationPrinciple;

public class Main {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario();
        funcionario.enviarNotificacao();
        funcionario.gerenciarPedido();

        Gerente gerente = new Gerente();
        gerente.enviarNotificacao();
        gerente.gerenciarPedido();
        gerente.gerarRelatorio();

        Entregador entregador = new Entregador();
        entregador.gerenciarEntrega();
    }
}

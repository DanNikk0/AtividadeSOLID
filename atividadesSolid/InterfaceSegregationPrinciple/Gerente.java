package InterfaceSegregationPrinciple;

public class Gerente implements InterfaceFuncionario, InterfaceGerente {
    @Override
    public void enviarNotificacao() {
        System.out.println("Notificação enviada para o cliente, por meio do gerente.");
    }

    @Override
    public void gerenciarPedido() {
        System.out.println("Pedidos gerenciados com sucesso, por meio do gerente.");
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("Relatório gerado com sucesso, por meio do gerente.");
    }
}

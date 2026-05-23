package InterfaceSegregationPrinciple;

public class Funcionario implements InterfaceFuncionario {
    
    @Override 
    public void enviarNotificacao() {
        System.out.println("Notificação enviada para o cliente.");
    }

    @Override
    public void gerenciarPedido() {
        System.out.println("Os pedidos foram gerenciados com sucesso.");
    }

}

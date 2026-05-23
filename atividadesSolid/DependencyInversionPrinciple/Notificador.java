package DependencyInversionPrinciple;

public class Notificador {
    public Notificacoes notificacacoes;

    public Notificador(Notificacoes notificacacoes) {
        this.notificacacoes = notificacacoes;
    }

    public void notificar() {
        notificacacoes.enviarNotificacao("Pedido em rota de entrega!!");
    }
}

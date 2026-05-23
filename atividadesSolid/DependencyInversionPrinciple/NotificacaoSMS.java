package DependencyInversionPrinciple;

public class NotificacaoSMS implements Notificacoes {
    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("SMS: " + mensagem);
    }
}

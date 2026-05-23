package DependencyInversionPrinciple;

public class NotificacaoEmail implements Notificacoes {
    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("Email: " + mensagem);
    }
}

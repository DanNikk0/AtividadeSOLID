package DependencyInversionPrinciple;

public class NotificacaoWhats implements Notificacoes {
    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("WhatsApp: " + mensagem);
    }    
}

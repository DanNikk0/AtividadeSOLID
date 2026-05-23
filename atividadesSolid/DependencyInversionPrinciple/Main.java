package DependencyInversionPrinciple;

public class Main {
    public static void main(String[] args) {
        Notificacoes notificacaoWhats = new NotificacaoWhats();
        Notificacoes notificacaoEmail = new NotificacaoEmail();
        Notificacoes notificacaoSMS = new NotificacaoSMS();

        Notificador notificador = new Notificador(notificacaoWhats);
        Notificador notificador2 = new Notificador(notificacaoEmail);
        Notificador notificador3 = new Notificador(notificacaoSMS);

        notificador.notificar();
        notificador2.notificar();   
        notificador3.notificar();
    }
}

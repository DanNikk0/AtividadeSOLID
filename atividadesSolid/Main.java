import DependencyInversionPrinciple.NotificacaoEmail;
import DependencyInversionPrinciple.NotificacaoSMS;
import DependencyInversionPrinciple.NotificacaoWhats;
import DependencyInversionPrinciple.Notificacoes;
import DependencyInversionPrinciple.Notificador;
import InterfaceSegregationPrinciple.Entregador;
import InterfaceSegregationPrinciple.Funcionario;
import InterfaceSegregationPrinciple.Gerente;
import LiskovSubstitutionPrinciple.Bebida;
import LiskovSubstitutionPrinciple.Hamburguer;
import LiskovSubstitutionPrinciple.Pizza;
import OpenClosedPrinciple.PagamentoCartao;
import OpenClosedPrinciple.PagamentoDinheiro;
import OpenClosedPrinciple.PagamentoPIX;
import SingleResponsibilityPrinciple.Pedido;
import SingleResponsibilityPrinciple.SalvarPedido;
import SingleResponsibilityPrinciple.VisualizarPedido;

public class Main {
    public static void main(String[] args) {

        System.out.println("--------------------------------");
        System.out.println("PEDIDOS E PRODUTOS");
        System.out.println("--------------------------------");

        SalvarPedido salvarPedido = new SalvarPedido();
        VisualizarPedido visualizarPedido = new VisualizarPedido();

        Pizza pizza = new Pizza("Mussarela", 30.00);
        Hamburguer hamburguer = new Hamburguer("X_burger", 35.00);
        Bebida bebida = new Bebida("Coca-cola", 10.00);

        Pedido pedidoPizza = new Pedido(pizza.getNome(), "Pedro",pizza.getPreco());
        Pedido pedidoHamburguer = new Pedido(hamburguer.getNome(), "Laura",hamburguer.getPreco());
        Pedido pedidoBebida = new Pedido(bebida.getNome(), "Airton",bebida.getPreco());

        salvarPedido.salvar(pedidoPizza);
        salvarPedido.salvar(pedidoHamburguer);
        salvarPedido.salvar(pedidoBebida);

        visualizarPedido.visualizar(pedidoPizza);
        visualizarPedido.visualizar(pedidoHamburguer);
        visualizarPedido.visualizar(pedidoBebida);

        System.out.println("--------------------------------");
        System.out.println("PAGAMENTOS");
        System.out.println("--------------------------------");

        PagamentoCartao pagamentoCartao = new PagamentoCartao();
        PagamentoDinheiro pagamentoDinheiro = new PagamentoDinheiro();
        PagamentoPIX pagamentoPIX = new PagamentoPIX();

        pagamentoCartao.pagar(pedidoPizza);
        pagamentoDinheiro.pagar(pedidoHamburguer);
        pagamentoPIX.pagar(pedidoBebida);

        System.out.println("--------------------------------");
        System.out.println("EMBALAGEM");
        System.out.println("--------------------------------");

        pizza.embalar();
        hamburguer.embalar();
        bebida.embalar();

        System.out.println("--------------------------------");
        System.out.println("EQUIPE");
        System.out.println("--------------------------------");

        Funcionario funcionario = new Funcionario();
        Entregador entregador = new Entregador();
        Gerente gerente = new Gerente();

        funcionario.enviarNotificacao();
        funcionario.gerenciarPedido();

        entregador.gerenciarEntrega();

        gerente.enviarNotificacao();
        gerente.gerenciarPedido();
        gerente.gerarRelatorio();

        System.out.println("--------------------------------");
        System.out.println("NOTIFICAÇÕES");
        System.out.println("--------------------------------");

        Notificacoes notificacaoEmail = new NotificacaoEmail();
        Notificacoes notificacaoSMS = new NotificacaoSMS();
        Notificacoes notificacaoWhats = new NotificacaoWhats();

        Notificador notificador = new Notificador(notificacaoEmail);
        Notificador notificador2 = new Notificador(notificacaoSMS);
        Notificador notificador3 = new Notificador(notificacaoWhats);

        notificador.notificar();
        notificador2.notificar();
        notificador3.notificar();
    }
}

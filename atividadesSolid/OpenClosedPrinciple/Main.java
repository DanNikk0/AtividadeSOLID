package OpenClosedPrinciple;

import SingleResponsibilityPrinciple.Pedido;

public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido("X_burger", "Joao", 35.00);
        PagamentoCartao pagamentoCartao = new PagamentoCartao();
        PagamentoDinheiro pagamentoDinheiro = new PagamentoDinheiro();
        PagamentoPIX pagamentoPIX = new PagamentoPIX();

        pagamentoCartao.pagar(pedido);
        pagamentoDinheiro.pagar(pedido);
        pagamentoPIX.pagar(pedido);
    }
}

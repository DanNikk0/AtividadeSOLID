package OpenClosedPrinciple;

import SingleResponsibilityPrinciple.Pedido;

public class PagamentoDinheiro extends Pagamento {
    @Override
    public void pagar(Pedido pedido) {
        System.out.println("Pagamento realizado em dinheiro no valor: " + pedido.getValor() + " reais.");
    }
}

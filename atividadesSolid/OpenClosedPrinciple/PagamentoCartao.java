package OpenClosedPrinciple;

import SingleResponsibilityPrinciple.Pedido;

public class PagamentoCartao extends Pagamento {
    @Override
    public void pagar(Pedido pedido) {
        System.out.println("Pagamento realizado com cartão no valor: " + pedido.getValor() + " reais.");
    }
}

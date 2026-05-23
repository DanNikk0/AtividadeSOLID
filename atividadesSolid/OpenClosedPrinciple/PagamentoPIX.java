package OpenClosedPrinciple;

import SingleResponsibilityPrinciple.Pedido;

public class PagamentoPIX extends Pagamento {
    @Override
    public void pagar(Pedido pedido) {
        System.out.println("Pagamento realizado com PIX no valor: " + pedido.getValor() + " reais.");
    }
    
}

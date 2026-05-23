package OpenClosedPrinciple;

import SingleResponsibilityPrinciple.Pedido;

public abstract class Pagamento {
    public abstract  void pagar(Pedido pedido);
}

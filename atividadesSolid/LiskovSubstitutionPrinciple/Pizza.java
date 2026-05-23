package LiskovSubstitutionPrinciple;

public class Pizza extends Produto {
    public Pizza(String nome, double preco) {
        super(nome, preco);
    }

    @Override
    public void embalar() {
        System.out.println("A pizza: " + getNome() + " foi embalada em uma caixa.");
    }
}

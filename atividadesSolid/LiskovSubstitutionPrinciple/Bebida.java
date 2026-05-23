package LiskovSubstitutionPrinciple;

public class Bebida extends Produto {
    public Bebida(String nome, double preco) {
        super(nome, preco);
    }

    @Override
    public void embalar() {
        System.out.println("A bebida: " + getNome() + " foi colocada em uma garrafa.");
    }
}

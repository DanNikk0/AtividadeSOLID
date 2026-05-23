package LiskovSubstitutionPrinciple;

public class Hamburguer extends Produto {
    public Hamburguer(String nome, double preco) {
        super(nome, preco);
    }

    @Override
    public void embalar() {
        System.out.println("O hambúrguer: " + getNome() + " foi embalada em um saco.");
    }
    
}

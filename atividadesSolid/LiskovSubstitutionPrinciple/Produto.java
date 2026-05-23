package LiskovSubstitutionPrinciple;

public class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public void embalar(){
        System.out.println("Produto embalado: " + nome);
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }
}

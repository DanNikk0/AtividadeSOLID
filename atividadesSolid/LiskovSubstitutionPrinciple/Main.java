package LiskovSubstitutionPrinciple;

public class Main {
    public static void main(String[] args) {
        Hamburguer hamburguer = new Hamburguer("Cheeseburger", 10.0);
        Bebida bebida = new Bebida("Refrigerante", 5.0);
        Pizza pizza = new Pizza("Calabresa", 20.0);

        hamburguer.embalar();
        bebida.embalar();
        pizza.embalar();
    }
}

package Ex02;

public class main {
    public static void main(String[] args) {
        Edificio predio = new Edificio("Predio", "Porto", "Rua bla bla", "Branco", 4, true);
        System.out.println(predio.getNome());
        System.out.println(predio.getCidade());
        System.out.println(predio.getRua());
        System.out.println(predio.getCor());
        System.out.println(predio.getAndares());
        if(predio.hasGaragens()) System.out.println("Tem garagens");
        else System.out.println("Não tem garagens");
    }
}

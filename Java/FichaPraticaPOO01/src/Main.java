import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Hello world!");
        Pessoa antonio = new Pessoa("Antonio", 28, 180);
        System.out.println(antonio.getNome());
        System.out.println(antonio.getIdade());
        System.out.println(antonio.getAlturaCM());
        antonio.setNome(input.nextLine());
        antonio.setIdade(input.nextInt());
        antonio.setAlturaCM(input.nextInt());
        System.out.println(antonio.getNome());
        System.out.println(antonio.getIdade());
        System.out.println(antonio.getAlturaCM());
    }
}
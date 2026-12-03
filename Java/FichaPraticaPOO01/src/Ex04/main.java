package Ex04;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String cor = input.nextLine();
        double raio = input.nextDouble();
        Circulo c = new Circulo(cor, raio);
        System.out.println(c.getArea());
        System.out.println(c.getPerimetro());
    }
}

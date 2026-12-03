package Ex03;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String cor = input.nextLine();
        double largura = input.nextDouble();
        double altura = input.nextDouble();
        Retangulo ret = new Retangulo(cor,largura, altura);
        System.out.println(ret.getArea());
        System.out.println(ret.getPerimetro());
    }
}

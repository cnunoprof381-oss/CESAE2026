package Ex08;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Produto produto1 = new Produto("Maça", 0.20);
        Produto produto2 = new Produto("Coca-Cola", 2.00);
        Produto produto3 = new Produto("Pão", 0.15);
        System.out.println("Insira o stock de maças: ");
        produto1.adquireSTK(input.nextInt());
        System.out.println("Insira o stock de Coca-Cola: ");
        produto2.adquireSTK(input.nextInt());
        System.out.println("Insira o stock de pão: ");
        produto3.adquireSTK(input.nextInt());
        produto1.sellProduct(10);
        produto2.sellProduct(20);
        produto3.sellProduct(30);
        produto1.setPrice(100);
        System.out.println(produto1.getStk());
        System.out.println(produto2.getStk());
        System.out.println(produto3.getStk());
    }
}

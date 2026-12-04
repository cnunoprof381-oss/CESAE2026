package Ex03;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean full = false;
        int numAlimento = 5;
        Animal boi = new Animal("Joca", "Boi", "Brazil", 1000, numAlimento, Reino.MAMÍFERO);
        String[] alimento = new String[numAlimento];
        for(int i = 0; i < alimento.length; i++){
                System.out.println("Insira um alimento que o animal coma: ");
                alimento[i] = input.nextLine();
        }
        boi.addAlimentacao(alimento);
        boi.exibirDetalhes();
        boi.comer("bife");
        boi.comer("Relva");
    }
}

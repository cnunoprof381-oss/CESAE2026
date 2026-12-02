package GrandeEcra;

import java.io.FileNotFoundException;
import java.util.Scanner;

import static GrandeEcra.Admin.adminCheck;
import static GrandeEcra.Admin.*;
import static GrandeEcra.Cliente.*;
import static GrandeEcra.Functions.clearScreen;
import static GrandeEcra.Functions.readDisplayContent;

public class GrandeEcra {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        boolean exit = false;
        do{
            System.out.println("\n==========GRANDEECRA==========");
            System.out.println("\nGrandes histórias merecem um grande ecrâ");
            System.out.println("1 - ADMIN\n2 - CLIENTE\n3 - SAIR");
            int option = input.nextInt();
            clearScreen();
            switch(option){
                case 1:
                    adminCheck();
                    break;
                case 2:
                    clientMenu();
                    break;
                case 3:
                    exit = true;
                    break;
                default:
                    System.out.println("That's not a valid option!!");
            }
        }while(!exit);
        readDisplayContent("files/GrandeEcra_Copyright.txt");
    }
}

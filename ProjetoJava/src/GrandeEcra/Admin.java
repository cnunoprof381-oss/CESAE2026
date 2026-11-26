package GrandeEcra;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import static GrandeEcra.Functions.*;

public class Admin {
    public static void adminCheck() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        boolean isAdmin = false;
        int fails = 0;
        String user, password;
        int temp = -1;
        String[][] adminFile =storeInMatriz("files/GrandeEcra_AdminLogin.csv");
        while(fails != 5 && !isAdmin){
            System.out.println("Username: ");
            user = input.nextLine();
            System.out.println("Password: ");
            password = input.nextLine();
            for(int i = 0; i < adminFile.length && !isAdmin; i++){

                if(user.equalsIgnoreCase(adminFile[i][0]) && password.equalsIgnoreCase(adminFile[i][1])){
                    temp = i;
                    isAdmin = true;
                }
            }
            if(!isAdmin) {
                fails++;
                System.out.println("Password ou Username errado!\nTentativas restantes: " + (5 - fails));
            }
        }
        if(isAdmin){
            System.out.println("Bem vindo user - " + adminFile[temp][0]);
            System.out.println("Press enter to continue");
            input.nextLine();
            clearScreen();
            adminMenu();

        }else{
            System.out.println("Voce excedeu o numero de tentativas");
            System.out.println("\nPressione enter para continuar.");
            input.nextLine();
            clearScreen();
        }
    }

    public static void adminMenu() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        int option = -1;
        do {
            System.out.println("1 - Consultar ficheiros\n2 - Estatisticas gerais de vendas\n3 - Receita por sala\n4 - Receita por filme\n5 - Top 3 filmes com maior receita\n6 - Resetar lotacao de uma sala\n 0 - Voltar");
            option = input.nextInt();
            switch(option){
                case 1:
                    clearScreen();
                    consultarFicheiros();
                    break;
                case 2:
                    clearScreen();
                    estaticasVendas();
                    break;
                case 3:
                    clearScreen();
                    receitaSala();
                    break;
                case 4:
                    clearScreen();
                    receitaFilms();
                    break;
                case 5:
                    clearScreen();
                    topFilms();
                    break;
                case 6:
                    clearScreen();
                    resetSala();
                    break;
                default:
                    clearScreen();
                    System.out.println("Opção invalida!!");
            }
        }while(option != 0);
    }

    public static void consultarFicheiros() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        int option = -1;
        do{
            System.out.println("Escolha o ficheiro que quer consultar:\n1 - Admin Login\n2 - Bilhetes\n3 - Cartaz\n4 - Copyright\n5 - Filmes\n6 - Quiz\n7 - Sala Mar\n8 - Sala Sol\n9 - Sol Terra\n0 - Voltar");
            option = input.nextInt();
            switch(option){
                case 1:
                    clearScreen();
                    readDisplayContent("files/GrandeEcra_AdminLogin.csv");
                    input.nextLine();
                    System.out.println("\n\n\nPressione enter para continuar");
                    input.nextLine();
                    clearScreen();
                    break;
                case 2:
                    clearScreen();
                    readDisplayContent("files/GrandeEcra_Bilhetes.csv");
                    input.nextLine();
                    System.out.println("\n\n\nPressione enter para continuar");
                    input.nextLine();
                    clearScreen();
                    break;
                case 3:
                    clearScreen();
                    readDisplayContent("files/GrandeEcra_Cartaz.txt");
                    input.nextLine();
                    System.out.println("\n\n\nPressione enter para continuar");
                    input.nextLine();
                    clearScreen();
                    break;
                case 4:
                    clearScreen();
                    readDisplayContent("files/GrandeEcra_Copyright.txt");
                    input.nextLine();
                    System.out.println("\n\n\nPressione enter para continuar");
                    input.nextLine();
                    clearScreen();
                    break;
                case 5:
                    clearScreen();
                    readDisplayContent("files/GrandeEcra_Filmes.csv");
                    input.nextLine();
                    System.out.println("\n\n\nPressione enter para continuar");
                    input.nextLine();
                    clearScreen();
                    break;
                case 6:
                    clearScreen();
                    readDisplayContent("files/GrandeEcra_Quiz.csv");
                    input.nextLine();
                    System.out.println("\n\n\nPressione enter para continuar");
                    input.nextLine();
                    clearScreen();
                    break;
                case 7:
                    clearScreen();
                    readDisplayContent("files/Sala_Mar.csv");
                    input.nextLine();
                    System.out.println("\n\n\nPressione enter para continuar");
                    input.nextLine();
                    clearScreen();
                    break;
                case 8:
                    clearScreen();
                    readDisplayContent("files/Sala_Sol.csv");
                    input.nextLine();
                    System.out.println("\n\n\nPressione enter para continuar");
                    input.nextLine();
                    clearScreen();
                    break;
                case 9:
                    clearScreen();
                    readDisplayContent("files/Sala_Terra.csv");
                    input.nextLine();
                    System.out.println("\n\n\nPressione enter para continuar");
                    input.nextLine();
                    clearScreen();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Introduza uma opção valida.");
            }
        }while(option != 0);
        clearScreen();
    }

    public static void estaticasVendas() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);

        double totalVendido = 0;

        String[][] tickets = storeInMatriz("files/GrandeEcra_Bilhetes.csv");
        for(int i = 0; i < tickets.length; i++){
            totalVendido += Double.parseDouble(tickets[i][10]);
        }
        double totalBilhetes = tickets.length;
        double valorMedio = totalVendido/totalBilhetes;
        System.out.println("Total de bilhetes vendidos: " + totalBilhetes + "\nReceita total: " + totalVendido + "€\nValor medio por bilhete: " + valorMedio + "€");
        System.out.println("Pressione enter para continuar: ");
        input.nextLine();
        clearScreen();

    }

    public static void receitaSala() throws FileNotFoundException {

        Scanner input = new Scanner(System.in);
        String[][] tickets = storeInMatriz("files/GrandeEcra_Bilhetes.csv");

        double totalMar = 0;
        double totalSol = 0;
        double totalTerra = 0;
        int ticketsMar = 0;
        int ticketsSol = 0;
        int ticketsTerra = 0;

        for(int i = 0; i < tickets.length; i++){
            if(tickets[i][6].equalsIgnoreCase("mar")){
                totalMar += Double.parseDouble(tickets[i][10]);
                ticketsMar++;
            }
            if(tickets[i][6].equalsIgnoreCase("sol")){
                totalSol += Double.parseDouble(tickets[i][10]);
                ticketsSol++;
            }
            if(tickets[i][6].equalsIgnoreCase("terra")){
                totalTerra += Double.parseDouble(tickets[i][10]);
                ticketsTerra++;
            }

        }
        System.out.println("Sala Mar:\nTotal Vendido = " + totalMar + "€\nTotal de Bilhetes: " + ticketsMar);
        System.out.println("\nSala Sol:\nTotal Vendido = " + totalSol + "€\nTotal de Bilhetes: " + ticketsSol);
        System.out.println("\nSala Terra:\nTotal Vendido = " + totalTerra + "€\nTotal de Bilhetes: " + ticketsTerra);
        System.out.println("Pressione enter para continuar");
        input.nextLine();

    }

    public static void receitaFilms() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        String[][] tickets = storeInMatriz("files/GrandeEcra_Bilhetes.csv");
        int option = 0;
        boolean exit = false;
        do{
            double totalVendido = 0;
            int totalTickets = 0;
            boolean found = false;
            System.out.println("Introduza o titulo do filme que quer pesquisar: ");
            String filmTitle = input.nextLine();
            for(int i = 0; i < tickets.length; i++){
                if(filmTitle.equalsIgnoreCase(tickets[i][5])){
                    totalVendido += Double.parseDouble(tickets[i][10]);
                    totalTickets++;
                    found = true;
                }
            }
            if(found) System.out.println(filmTitle + ": Receita: " + totalVendido + "€; Total de bilhetes vendidos: " + totalTickets + ".");
            else System.out.println("Filme não encontrado.");
            System.out.println("Quer continuar? 1. Sim 2. Não");
            option = input.nextInt();
            input.nextLine();
            if(option == 2) exit = true;
        }while(!exit);

    }

    public static void topFilms(){

    }

    public static void resetSala(){

    }
}

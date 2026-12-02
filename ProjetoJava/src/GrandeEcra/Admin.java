package GrandeEcra;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

import static GrandeEcra.Functions.*;


public class Admin {
    /**
     * Metodo responsável pela autenticação de admin.
     */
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
    /**
     * Metodo responsável pelo menu do admin. Simplesmente chama os metodos dependendo da opção que o user escolher.
     */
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

    /**
     * Metodo responsável pela consulta dos ficheiros. Usa readDisplayContent imprimir na consola o ficheiro que o user escolhe através de um menu switch case.
     */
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

    /**
     * Metodo que percorre o ficheiro de bilhetes inteiro e encontra qual o filme que vendou mais, o total de bilhetes vendidos e a media vendida.
     */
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

    /**
     * Metodo que permite o user escolher um sala e imprimir o numero de vendas dessa.
     */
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

    /**
     * Metodo que permite o utilizador pesquisar um filme e obter toda a informação sobre ele, incluindo o numero de vendas
     */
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
    /**
     * Metodo que encontra os top 3 filmes mais vendidos.
     */
    public static void topFilms() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        double maior = -1;
        String[][] tickets = storeInMatriz("files/GrandeEcra_Bilhetes.csv");
        String[][] ranking = new String[fileGetLineNum("files/GrandeEcra_Bilhetes.csv", true)][2];
        String[][] topThree = new String[3][2];
        String currentFilm = "";
        int temp = -1;
        double totalVendido = 0;
        for(int i = 0; i < tickets.length; i++){
            currentFilm = tickets[i][5];
            for(int j = 0; j < tickets.length; j++){
                if(tickets[j][5].equalsIgnoreCase(currentFilm)){
                    totalVendido += Double.parseDouble(tickets[j][10]); // Esta parte podia estar muito melhor.
                }

            }

            boolean alreadyExists = false;

            for(int k = 0; k < ranking.length; k++){
                if(currentFilm.equalsIgnoreCase(ranking[k][0])){ // verifica se o filme ja existe no array. Podia estar antes do calculo do total vendido
                    alreadyExists = true;                        // Contudo tou com receio de mexer nesta catastrofe.
                }
            }

            if(!alreadyExists){
                ranking[i][0] = currentFilm;
                ranking[i][1] = Double.toString(totalVendido);
            }
            totalVendido = 0;
        }
        int counter = 0;
        while(counter < 3){
            for(int i = 0; i < ranking.length; i++){
                if(ranking[i][0] != null){
                    if(Double.parseDouble(ranking[i][1]) > maior){
                        maior = Double.parseDouble(ranking[i][1]); // encontra os 3 maiores valores com o counter a servir de limite
                        temp = i;
                    }
                }
            }
            topThree[counter][0] = ranking[temp][0];
            topThree[counter][1] = Double.toString(maior);
            ranking[temp][1] = "-1"; // troca o valor para -1 assim permitindo verificar qual é o seguinte valor maior.
            maior = 0;
            counter++;
        }
        String[][] films = storeInMatriz("files/GrandeEcra_Filmes.csv");
        for(int i = 0; i < topThree.length; i++){
            for(int j = 0; j < films.length; j++){
                if(topThree[i][0].equalsIgnoreCase(films[j][1])){
                    for(int k = 0; k < films[0].length; k++){
                        System.out.print(films[j][k] + " ");
                    }
                    System.out.print(" Total Vendido: " + topThree[i][1] + "€");
                }
            }
            System.out.println();
        }
        System.out.println("Pressione enter para continuar.");
        input.nextLine();
        clearScreen();
    }
    /**
     * Metodo que troca todos os valores "1" das salas para "0". Imprime o numero de lugares libertados e numero total de lugares na sala.
     */

    public static void resetSala() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        int opcao = -1;
        boolean exit = false;
        do {
            System.out.println("Selecione a sala:\n1. Sala Mar.\n2. Sala Sol.\n3. Sala Terra.\n0. Voltar");
            opcao = input.nextInt();
            String path = "", name = "";
            switch (opcao) {
                case 1:
                    path = "files/Sala_Mar.csv";
                    name = "Mar";
                    break;
                case 2:
                    path = "files/Sala_Sol.csv";
                    name = "Sol";
                    break;
                case 3:
                    path = "files/Sala_Terra.csv";
                    name = "Terra";
                    break;
                default:
                    exit = true;
            }
            if(!exit){

                String[][] sala = storeInMatriz(path);
                System.out.println("Confirma a reposição da lotação? 1. Sim; 2. Não");
                int confirmation = input.nextInt(), freed = 0, total = 0;
                if(confirmation == 1){
                    for(int i = 0; i < sala.length; i++){
                        for(int j = 0; j < sala[0].length; j++){
                            if(sala[i][j].equalsIgnoreCase("1")){
                                sala[i][j] = "0";
                                freed += 1;
                            }
                            total += 1;
                        }
                    }
                    File file = new File(path);
                    PrintWriter printWriter = new PrintWriter(file);
                    for(int i = 0; i < sala.length; i++){
                        for(int j = 0; j < sala[0].length; j++){
                            printWriter.print(sala[i][j] + ";");
                        }
                        printWriter.println();
                    }
                    printWriter.close();
                    System.out.println("Lugares liberados: " + freed);
                    System.out.println("Sala " + name + " " + total + " lugares disponiveis de " + total);
                    System.out.println("Quer resetar outra sala? 1 - Sim; 2 - Não" );
                    opcao = input.nextInt();
                    if(opcao == 2) exit = true;
                    clearScreen();
                }
            }
        }while(!exit);
    }
}

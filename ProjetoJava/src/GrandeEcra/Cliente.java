package GrandeEcra;

import java.io.FileNotFoundException;
import java.util.Scanner;

import static GrandeEcra.Functions.*;

public class Cliente {

    public static void clientMenu() throws FileNotFoundException {

        boolean exit = false;
        int option = 0;

        do{
            Scanner input = new Scanner(System.in);
            System.out.println("Selecione o que pretende:\n1 - Novo Registo\n2 - Consultar cartaz cinematográfico\n3 - Pesquisar filmes\n4 - Visualizar mapa de uma sala\n5 - Reservar bilhetes\n6 - Recomendar filmes\n7 - Quiz cinematográfico\n0 - Voltar");
            option = input.nextInt();
            switch(option){
                case 1:
                    clearScreen();
                    newClient();
                    break;
                case 2:
                    clearScreen();
                    consultFlier();
                    break;
                case 3:
                    clearScreen();
                    searchFilm();
                    break;
                case 4:
                    clearScreen();
                    checkRoom();
                    break;
                case 5:
                    clearScreen();
                    preorderTickets();
                    break;
                case 6:
                    clearScreen();
                    recommendFilm();
                    break;
                case 7:
                    clearScreen();
                    quiz();
                    break;
                case 0:
                    exit = true;
                    break;
            }
        }while(!exit);
    }

    public static void newClient(){
        Scanner input = new Scanner(System.in);
        String email = "";
        System.out.println("Insira o seu nome: ");
        String nome = input.nextLine();
        while(!email.contains("@")){
            System.out.println("Insira o seu email: ");
            email = input.nextLine();
            if(!email.contains("@")){
                System.out.println("Insira um email valido!!!");
            }
        }
        System.out.println("Contacto telefonico: ");
        String telefone = input.nextLine();
        System.out.println("Cliente criado com sucesso!\nNome: " + nome + "\nEmail: " + email + "\nTelefone: " + telefone);
        System.out.println("\nPressione enter para continuar.");
        input.nextLine();
        clearScreen();
    }

    public static void consultFlier() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        readDisplayContent("files/GrandeEcra_Cartaz.txt");
        System.out.println("Pressione enter para continuar.");
        input.nextLine();
        clearScreen();
    }

    public static void searchFilm() throws FileNotFoundException {

        Scanner input = new Scanner(System.in);
        String filmTitle = "";
        int temp = -1, opcao = -1;
        boolean exit = false;
        do{
            boolean found = false;
            System.out.println("Insira o titulo do filme: ");
            filmTitle = input.nextLine();
            String[][] film = storeInMatriz("files/GrandeEcra_Filmes.csv");
            for(int i = 0; i < film.length && !found; i++){
                if (filmTitle.equalsIgnoreCase(film[i][1])) {
                    found = true;
                    temp = i;

                }
            }
            if(found){
                System.out.println("Titulo do filme: " + film[temp][1] + " Genero: " + film[temp][2] + " Diretor: " + film[temp][3] + " Ano: " + film[temp][4] + " Duração: " + film[temp][5] + " Idade minima: " + film[temp][6] + " Classificação: " + film[temp][7]);
            }else System.out.println("Filme não encontrado");
            System.out.println("Quer pesquisar outro filme? 1. Sim; 2. Não");
            opcao = input.nextInt();
            input.nextLine();
            if(opcao == 2) exit = true;
        }while(!exit);

    }

    public static void checkRoom() throws FileNotFoundException {

        String[] alfabeto = {"A","B","C","D","E","F","G","H","I","J","K", "L", "M", "N"};
        Scanner input = new Scanner(System.in);
        boolean exit = false;
        int opcao = 0;
        do{
            System.out.println("Selecione a sala:\n1. Sala Mar.\n2. Sala Sol.\n3. Sala Terra.\n4. Voltar");
            opcao = input.nextInt();
            String path = "";
            switch(opcao){
                case 1:
                    path = "files/Sala_Mar.csv";
                    break;
                case 2:
                    path = "files/Sala_Sol.csv";
                    break;
                case 3:
                    path = "files/Sala_Terra.csv";
                    break;
                case 4:
                    exit = true;
                    break;
                default:
                    exit = true;

            }
            if(!exit){
                int ocupado = 0, livre = 0, lotacao = 0;
                String[][] sala = storeInMatriz(path);
                for(int i = 0; i < sala[0].length + 1; i++){
                    if(i == 0) System.out.print(" ");
                    else System.out.print(i + " ");
                }
                System.out.println();
                for(int i = 0; i < sala.length; i++){
                    System.out.print(alfabeto[i] + " ");
                    for(int j = 0; j < sala[0].length; j++){
                        if(sala[i][j].equalsIgnoreCase("1")){
                            System.out.print("X ");
                            ocupado++;
                            lotacao++;

                        }else{
                            System.out.print("O ");
                            livre++;
                            lotacao++;
                        }
                    }
                    System.out.println();
                }
                System.out.println("Lotação: " + lotacao + " Disponiveis: " + livre + " Ocupados: " + ocupado);
                System.out.println("Quer pesquisar outra sala? 1. Sim. 2. Não" );
                opcao = input.nextInt();
                if(opcao == 2) exit = true;
            }

        }while(!exit);
    }

    public static void preorderTickets(){

    }

    public static void recommendFilm(){

    }

    public static void quiz(){

    }

}

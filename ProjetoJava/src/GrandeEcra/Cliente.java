package GrandeEcra;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

import static GrandeEcra.Functions.*;

public class Cliente {

    public static void clientMenu() throws FileNotFoundException {

        boolean exit = false;
        int option;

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
        String filmTitle;
        int temp = -1, opcao;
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
        int opcao;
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

    public static void preorderTickets() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        String[] alfabeto = {"A","B","C","D","E","F","G","H","I","J","K", "L", "M", "N"};
        int opcao;
        boolean exit = false;
        String path = "";
        do{
            System.out.println("Em que sala quer reservar os bilhetes? 1 - Mar; 2 - Sol; 3 - Terra");
            opcao = input.nextInt();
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
                case 0:
                    exit = true;
                    break;
                default:
                    exit = true;

            }
            if(!exit){
                int numero, place = -1;
                String fila;
                boolean areThereFreeSpaces = true, roomOccupied = true;
                String[][] sala = storeInMatriz(path);
                File file = new File(path);
                for(int i = 0 ; i < sala[0].length; i++){
                    System.out.print(i + " ");
                }
                System.out.println();
                for(int i = 0; i < sala.length; i++){
                    System.out.print(alfabeto[i] + " ");
                    for(int j = 0; j < sala[0].length; j++){
                        if(sala[i][j].equalsIgnoreCase("1")){
                            System.out.print("X ");

                        }else{
                            roomOccupied = false;
                            System.out.print("O ");
                        }
                    }
                    System.out.println();
                }
                if(!roomOccupied){
                    System.out.println("Quantos bilhetes pretende reservar? ");
                    numero = input.nextInt();
                    input.nextLine();
                    System.out.println("Selecione a fila: ");
                    fila = input.nextLine();
                    while(place == -1 && numero != 0 && areThereFreeSpaces){
                        areThereFreeSpaces = false;
                        boolean isOccupied = false;
                        System.out.print("Selecione o lugar que pretende: ");
                        place = input.nextInt();
                        if(place > sala[0].length || place < 1){
                            System.out.println("Insira um lugar valido");
                            place = -1;
                        }
                        for(int i = 0; i < sala.length && !isOccupied; i++){
                            if(alfabeto[i].equalsIgnoreCase(fila)){
                                if(sala[i][place - 1].equalsIgnoreCase("1")){
                                    System.out.println("Lugar ocupado");
                                    isOccupied = true;
                                    place = -1;
                                }else{
                                    sala[i][place - 1] = "1";
                                    System.out.println("Lugar reservado");
                                    isOccupied = true;
                                    place = -1;
                                    numero--;
                                }
                            }
                            for(int j = 0; j < sala[0].length; j++){
                                if (sala[i][j].equalsIgnoreCase("0"))
                                {
                                    areThereFreeSpaces = true;
                                    break;
                                }
                            }
                        }
                        if(!areThereFreeSpaces){
                            System.out.println("Fila completamente ocupada");
                        }
                    }
                    PrintWriter printWriter = new PrintWriter(file);
                    for(int i = 0; i < sala.length; i++){
                        for(int j = 0; j < sala[0].length; j++){
                            printWriter.print(sala[i][j] + ";");
                        }
                        printWriter.println();
                    }
                    printWriter.close();

                }else exit = true;
            }
        }while(!exit);
    }

    public static void recommendFilm() throws FileNotFoundException {

        Scanner input = new Scanner(System.in);
        int classificacao = 0, maior = -1, temp = -1, counter = 0;
        boolean existsFilmForAge = false;
        String[][] films = storeInMatriz("files/GrandeEcra_Filmes.csv");
        System.out.println("De medida a encontrar o melhor film para si, iremos fazer umas quantas questões.");
        System.out.println("Quantos anos tem? ");
        int idade = input.nextInt();
        input.nextLine();
        System.out.println("Qual é o seu genero de filme favorito?");
        String genre = input.nextLine();
        System.out.println("Duração do filme?");
        int duration = input.nextInt();
        System.out.println("Ano de lançamento preferido");
        int year = input.nextInt();
        String[][] ranking = new String[films.length][3];
        String[][] topThree = new String[3][3];
        for(int i = 0; i < topThree.length; i++){
            for(int j = 0; j < topThree[0].length; j++){
                topThree[i][j] = "-1";
            }
        }
        for(int i = 0; i < films.length; i++){
            if(idade >= Integer.parseInt(films[i][6])){
                if(genre.equalsIgnoreCase(films[i][2])) classificacao += 30;
                if(duration >= Integer.parseInt(films[i][5])) classificacao += 20;
                if(year <= Integer.parseInt(films[i][4])) classificacao += 10;
                if(Double.parseDouble(films[i][7]) >= 8.0) classificacao += 20;
                if(Double.parseDouble(films[i][7]) >= 9.0) classificacao += 10;
                ranking[i][0] = films[i][1];
                ranking[i][1] = Integer.toString(classificacao);
                ranking[i][2] = films[i][7];
                existsFilmForAge = true;
            }
            classificacao = 0;
        }
        if(existsFilmForAge){
            for(int i = 0; i < ranking.length; i++) {
                if(ranking[i][0] != null){
                    for (int j = i + 1; j < ranking.length; j++) {
                        if(ranking[j][0] != null){
                            if (Integer.parseInt(ranking[i][1]) == Integer.parseInt(ranking[j][1])) {
                                if (Double.parseDouble(ranking[i][2]) < Double.parseDouble(ranking[j][2])) {
                                    String temp_name = ranking[i][0];
                                    String temp_score = ranking[i][1];
                                    String temp_classification = ranking[i][2];
                                    ranking[i][0] = ranking[j][0];
                                    ranking[i][1] = ranking[j][1];
                                    ranking[i][2] = ranking[j][2];
                                    ranking[j][0] = temp_name;
                                    ranking[j][1] = temp_score;
                                    ranking[j][2] = temp_classification; // Não sei melhor maneira de fazer isto.
                                }
                            }
                        }
                    }
                }
            }
            while(counter < 3){
                for(int i = 0; i < ranking.length; i++){
                    if(ranking[i][0] != null){
                        if(Integer.parseInt(ranking[i][1]) > maior){
                            maior = Integer.parseInt(ranking[i][1]);
                            temp = i;
                        }
                    }
                }
                topThree[counter][0] = ranking[temp][0];
                topThree[counter][1] = Integer.toString(maior);
                topThree[counter][2] = ranking[temp][2];
                maior = 0;
                ranking[temp][1] = "-1";
                counter++;
            }

            for(int i = 0; i < topThree.length; i++){
                for(int j = 0; j < topThree[0].length; j++){
                    System.out.print(topThree[i][j] + " ");
                }
                System.out.println();
            }
            input.nextLine();
            System.out.println("Pressione enter para continuar");
            input.nextLine();
            clearScreen();
        }else {
            clearScreen();
            System.out.println("Não existe filme para o seu limite de idade neste ficheiro.");
            input.nextLine();
            input.nextLine();
            clearScreen();
        }

    }

    public static void quiz() throws FileNotFoundException {

        Random r = new Random();
        Scanner input = new Scanner(System.in);
        int opcao = -1;
        int questionNum = 0;
        boolean triedOnce = false, valid = false;
        while(opcao < 1 || opcao > 3){
            if(!triedOnce) System.out.println("Bem vindo ao quiz cinematografico!");
            else System.out.println("Insira um numero valido.");
            System.out.println("Insira o numero de questões a que deseja responder:\n1. 5 perguntas\n2. 10 perguntas\n3. 15 perguntas");
            opcao = input.nextInt();
            triedOnce = true;
            clearScreen();
            switch(opcao){
                case 1:
                    questionNum = 5;
                    valid = true;
                    break;
                case 2:
                    questionNum = 10;
                    valid = true;
                    break;
                case 3:
                    questionNum = 15;
                    valid = true;
                    break;
            }
            if(valid){
                int[] questions = new int[questionNum];
                Arrays.fill(questions, -1);
                String[][] quizFile = storeInMatriz("files/GrandeEcra_Quiz.csv");
                for(int i = 0; i < questions.length; i++){
                    boolean alreadyExists = true, repeated = false;
                    while(alreadyExists){
                        int num = r.nextInt(quizFile.length);
                        for(int j = 0; j < questions.length && !repeated; j++){
                            if(num == questions[j]) repeated = true;
                        }
                        for(int k = 0; k < questions.length && alreadyExists && !repeated; k++){
                            if(questions[k] == -1){
                                alreadyExists = false;
                                questions[k] = num;
                            }
                        }
                        if(repeated) repeated = false;
                    }
                }
                int resposta;
                double media = 0, correct = 0;
                for(int i = 0; i < questions.length; i++){
                    System.out.println("Respostas certas: " + media  + "%\n");
                    System.out.print("\nPergunta " + (i+1) + " de " + questions.length + ": ");
                    System.out.println(" " + quizFile[questions[i]][0]);
                    System.out.println("1. " +  quizFile[questions[i]][1] + "\n2. " + quizFile[questions[i]][2] + "\n3. " + quizFile[questions[i]][3] + "\n4. " + quizFile[questions[i]][4] + "\n");
                    resposta = input.nextInt();
                    String respostaCerta = quizFile[questions[i]][5];
                    if(Integer.toString(resposta).equalsIgnoreCase(quizFile[questions[i]][5])){
                        correct++;
                        media = (correct / questions.length) * 100;
                        System.out.println("Resposta certa!!!!\n");
                    }else System.out.println("Resposta errada. Resposta certa: " + quizFile[questions[i]][Integer.parseInt(respostaCerta)] + "\n");
                }
                String message = "";
                System.out.println("Fim do quiz, acertou " + (int) Math.floor(correct) + " de " + questions.length);
                System.out.println("Percentagem: " + media + "%");
                if(media < 25) message = "So veio pelas pipocas.";
                if(media >= 25 && media < 50) message = "Só vê ao domingo à tarde";
                if(media >= 50 && media < 75) message = "Cinéfilo de bancada";
                if(media >= 75 && media < 100) message = "Spielberg da freguesia";
                if(media == 100) message = "Óscar de ouro";
                System.out.println("A sua classificação é: " + message);
                System.out.println("Quer fazer outro quiz? 1. Sim; 2. Não");
                if(input.nextInt() == 1){
                    triedOnce = false;
                    opcao = -1;
                }
                clearScreen();
            }
        }
    }
}

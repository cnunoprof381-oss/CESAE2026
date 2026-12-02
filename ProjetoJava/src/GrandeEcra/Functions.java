package GrandeEcra;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Functions {

    /**
     * Metodo para encontrar o numero de linhas de um ficheiro.
     * @param path localização do ficheiro
     * @param avancarCabecalho determina se é necessário avançar o cabeçalho de um ficheiro .csv
     */
    public static int fileGetLineNum(String path, boolean avancarCabecalho){
        try{
            File file = new File(path);
            Scanner sc = new Scanner(file);
            if(avancarCabecalho)
            {
                sc.nextLine();
            }
            int n = 0;
            while(sc.hasNext()){
                sc.nextLine();
                n++;
            }
            return n;
        }catch(FileNotFoundException exc){
            System.out.println("File not found.");
            return 0;
        }
    }

    /**
     * Metodo para encontrar o numero de colunas de uma linha de um ficheiro .csv usando o metodo split de uma string para armazenar um linha de um ficheiro num array de strings..
     * @param path localização do ficheiro
     * @param separador determina o regex usado no metodo split.
     */
    public static int fileGetColumn(String path, String separador){
        try{
            File file = new File(path);
            Scanner sc = new Scanner(file);
            int columns = 0;
            String line = "";
            while(sc.hasNext()){
                line = sc.nextLine();
                String[] split = line.split(separador);
                columns = split.length;
            }
            return columns;
        }catch(FileNotFoundException exc){
            System.out.println("File not found.");
            return 0;
        }
    }

    /**
     * Metodo para inserir um ficheiro inteiro dentro de uma matriz de strings.
     * @param path localização do ficheiro
     */
    public static String[][] storeInMatriz(String path) throws FileNotFoundException {

            File file = new File(path);
            Scanner sc = new Scanner(file);
            boolean advance = true;
            String line = "";
            int counter = 0;
            if(path.equals("files/GrandeEcra_AdminLogin.csv") || path.equals("files/Sala_Mar.csv") || path.equals("files/Sala_Sol.csv") || path.equals("files/Sala_Terra.csv")){
                advance = false;
            }
            String[][] matriz = new String[fileGetLineNum(path, advance)][fileGetColumn(path, ";")];
            if(advance)
            {
                sc.nextLine();
            }
            while(sc.hasNext()){
                line = sc.nextLine();
                String[] split = line.split(";");
                if(!split[0].isEmpty())
                {
                    for(int i = 0; i < split.length; i++){
                        matriz[counter][i] = split[i];
                    }
                    counter++;
                }
            }
            return matriz;
    }

    /**
     * Metodo para demonstrar um ficheiro na consola
     * @param path localização do ficheiro
     */
    public static void readDisplayContent(String path) throws FileNotFoundException {
        File file = new File(path);
        Scanner sc = new Scanner(file);
        String line = "";
        while(sc.hasNext()){
            line = sc.nextLine();
            System.out.println(line);
        }
    }
    /**
     * Metodo que "limpa" a consola utilizando um ciclo for para fazer um println 50 vezes.
     */
    public static void clearScreen(){
        for(int i = 0; i < 50; i++){
            System.out.println();
        }
    }
}


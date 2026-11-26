package GrandeEcra;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Functions {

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

    public static void readDisplayContent(String path) throws FileNotFoundException {
        File file = new File(path);
        Scanner sc = new Scanner(file);
        String line = "";
        while(sc.hasNext()){
            line = sc.nextLine();
            System.out.println(line);
        }
    }
    public static void clearScreen(){
        for(int i = 0; i < 50; i++){
            System.out.println();
        }
    }
}


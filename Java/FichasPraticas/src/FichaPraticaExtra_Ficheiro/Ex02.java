package FichaPraticaExtra_Ficheiro;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ex02 {
    public static void frequentWord(String path) throws FileNotFoundException {
        File file = new File(path);
        Scanner sc = new Scanner(file);
        String line = "";
        int counter = 0;
        int contagemPalavraMaisFrequente = -1;
        String word = "";
        String temp = "";
        while (sc.hasNext()) {
            line = sc.nextLine();
            temp += line;
        }
        String[] split = temp.split(" ");
        for(int i = 0; i < split.length; i++){
            for(int j = i + 1; j < split.length; j++){
                if(split[i].equalsIgnoreCase(split[j])) counter++;
            }
            if(counter > contagemPalavraMaisFrequente){
                System.out.println("Troquei a palavra para: "+split[i]+ " porque apareceu "+counter+" vezes");
              word = split[i];
              contagemPalavraMaisFrequente=counter;
            }
            counter = 0;
        }
        System.out.println(word);
    }

    public static void main(String[] args) throws FileNotFoundException {
        frequentWord("FichaPratica07/Files/exercicio_03.txt");
    }
}


package FichaPraticaExtra_Ficheiro;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ex02_extra {
    public static void frequentWord(String path) throws FileNotFoundException {
        File file = new File(path);
        Scanner sc = new Scanner(file);
        String line = "";
        int counter = 1;
        int contagemPalavraMaisFrequente = -1;
        boolean alreadyExists = false;
        String word = "";
        String temp = "";
        while (sc.hasNext()) {
            line = sc.nextLine();
            if(!line.isEmpty()) temp += line;
        }
        String[] split = temp.split(" ");
        String[] array = new String[split.length];

        for(int i = 0; i < split.length; i++){
            for(int j = i + 1; j <= split.length; j++){
                if(!split[i].isEmpty()) {
                    if (split[i].equalsIgnoreCase(array[i])) {
                        alreadyExists = true;
                    }
                    if (!alreadyExists) {
                        array[i] = split[i].replace(",", "").replace(".", "").toLowerCase();
                    }
                }
            }
            if(alreadyExists){
                alreadyExists = false;
            }
            System.out.println(array[i]);
        }

        int[][] matriz = new int[array.length][2];
        int posicao = 0;
        boolean found;

        for(int i = 0; i < array.length; i++){

            found = false;

            for(int j = 0; j < posicao && !found; j++){
                if(array[i].equalsIgnoreCase(array[matriz[j][0]])){ //compara a palavra actual com as palavras já encontradas (indice da primeira ocorrencia)
                    matriz[j][1]++;  //incrementa o contador
                    found = true;
                }
            }

            if(!found){
                matriz[posicao][0] = i; //indice no array da primeira occorencia da palavra
                matriz[posicao][1] = 1; //inicia contador a 0
                posicao++;
            }
        }

    }

    public static void main(String[] args) throws FileNotFoundException {
        frequentWord("FichaPratica07/Files/exercicio_03.txt");
    }
}

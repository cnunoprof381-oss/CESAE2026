package FichaPraticaExtra_Ficheiro;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Ex01 {
    public static void writeRewrite(String path, String path2, String word) throws FileNotFoundException {
        File fileOriginal = new File(path);
        File fileCopia = new File(path2);
        Scanner sc = new Scanner(fileOriginal);
        boolean wordExists = false;
        String line = "";
        PrintWriter printWriter = new PrintWriter(fileCopia);
        while(sc.hasNext()){
            line = sc.nextLine();
            String[] split = line.split(" ");
            for(int i = 0; i < split.length && !wordExists; i++){

                if(word.equalsIgnoreCase(split[i])) wordExists = true;

            }
            if(wordExists){
                printWriter.println(line);
                wordExists = false;
            }
        }
        printWriter.close();
    }

    public static void main(String[] args) throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        System.out.println("Insira a palavra que pretende encontrar: ");
        String word = input.nextLine();
        writeRewrite("FichaPratica07/Files/exemplo1.txt", "FichaPratica07/Files/exemplo2.txt", word);

    }
}

package FichaPratica07;

import javax.imageio.stream.ImageInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Ficheiro {

    public static void wordLineCount(String path) {
        File file = new File("FichaPratica07/file.txt");
        String line = "";
        int wordCount = 0;
        int lineCount = 0;
        try {
            Scanner sc = new Scanner(file);
            while(sc.hasNext()){
                line = sc.nextLine();
                String[] split = line.split(" ");
                wordCount += split.length;
                lineCount++;
                for(int i = 0; i < split.length; i++){
                    System.out.print(split[i] + " ");
                }
                System.out.println();
            }
            System.out.println("\nTotal amount of words: " + wordCount);
            System.out.println("Total amount of lines: " + lineCount);
            sc.close();
        }catch(FileNotFoundException exc){
            System.out.println("File was not found.");
        }
    }

    public static int contarColunas(String path, String seperador) throws FileNotFoundException {
        File file = new File(path);
        Scanner sc = new Scanner(file);
        String line = sc.nextLine();
        String[] separation = line.split(seperador);
        return separation.length;
    }

    public static void writeIntoFile(String path, String write) throws FileNotFoundException {
        File file = new File(path);
        PrintWriter printWriter = new PrintWriter(file);

    }

    public static void main(String[] args) {
        wordLineCount("FichaPratica07/file.txt");
    }

}

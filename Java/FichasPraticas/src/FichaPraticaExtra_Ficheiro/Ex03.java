package FichaPraticaExtra_Ficheiro;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ex03 {
    public static int lineNumber(String path){
        try{
            File file = new File(path);
            Scanner sc = new Scanner(file);
            int number = 0;

            while(sc.hasNext()){
                sc.nextLine();
                number++;
            }
            sc.close();
            return number;

        }catch(FileNotFoundException exc){
            System.out.println("File not found.");
            return 0;
        }
    }


}

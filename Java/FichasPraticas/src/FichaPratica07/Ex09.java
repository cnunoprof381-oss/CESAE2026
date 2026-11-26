package FichaPratica07;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ex09 {
    public static String[][] getInfo(String path){
        String[][] matriz = new String[getLineNum(path)][4];
        try{
           File file = new File(path);
           Scanner sc = new Scanner(file);
           sc.nextLine();
           int counter = 0;

           while(sc.hasNext()){
               String line = sc.nextLine();
               String[] split = line.split(",");
               for(int i = 0; i < split.length; i++){
                   matriz[counter][i] = split[i];
               }
               counter++;
           }
           for(int i = 0; i < matriz.length; i++){
               for(int j = 0; j < 4; j++){
                   System.out.print(matriz[i][j] + " ");
               }
               System.out.println();
           }

       }catch(FileNotFoundException exc){
           System.out.println("File not found");
       }
        return matriz;

    }

    public static int getLineNum(String path){
        int n = 0;
        try{
            File file = new File(path);
            Scanner sc = new Scanner(file);
            sc.nextLine();
            while(sc.hasNext()){
                sc.nextLine();
                n++;
            }


        }catch(FileNotFoundException exc){
            System.out.println("File not found.");
        }
        return n;
    }

    public static void getCategory(String[][] a) {
        Scanner input = new Scanner(System.in);
        boolean musicaDoGeneroCerto=false;

        System.out.print("Select the genre you wish to look for: ");
        String opcao = input.nextLine();
        for(int i = 0; i < a.length; i++){
            for(int j = 0; j < a[0].length; j++){
                if(opcao.equalsIgnoreCase(a[i][2])){
                    musicaDoGeneroCerto=true;
                    System.out.print(a[i][j] + " ");
                }
            }
            if(musicaDoGeneroCerto){
                System.out.println();
            }

            musicaDoGeneroCerto=false;

        }
    }

    public static void getArtist(String[][] a) {
        Scanner input = new Scanner(System.in);
        boolean musicaDoArtistaCerto=false;

        System.out.print("Select the artist you wish to look for: ");
        String opcao = input.nextLine();
        for(int i = 0; i < a.length; i++){
            for(int j = 0; j < a[0].length; j++){
                if(opcao.equalsIgnoreCase(a[i][1])){
                    musicaDoArtistaCerto=true;
                    System.out.print(a[i][j] + " ");
                }
            }
            if(musicaDoArtistaCerto){
                System.out.println();
            }
            musicaDoArtistaCerto=false;

        }
    }

    public static void getMusic(String[][] a){
        Scanner sc = new Scanner(System.in);
        boolean musicExists = false;
        System.out.print("Input the title of the song: ");
        String input = sc.nextLine();
        for(int i = 0; i < a.length; i++){
            for(int j = 0; j < a[0].length; j++){
                if(input.equalsIgnoreCase(a[i][0])){
                    System.out.print(a[i][j] + " ");
                    musicExists = true;
                }
            }
            if(musicExists){
                System.out.println();
                musicExists = false;
            }
        }
    }

    public static void getTime(String[][] a){
        Scanner sc = new Scanner(System.in);
        boolean musicExists = false;
        System.out.print("Input the duration of the song: ");
        String input = sc.nextLine();
        for(int i = 0; i < a.length; i++){
            for(int j = 0; j < a[0].length; j++){
                if(input.equalsIgnoreCase(a[i][3])){
                    System.out.print(a[i][j] + " ");
                    musicExists = true;
                }
            }
            if(musicExists){
                System.out.println();
                musicExists = false;
            }
        }
    }

    public static void longestSong(String[][] a){
        Scanner sc = new Scanner(System.in);
        int maior = 0;
        int seconds = 0;
        int temp = 0;
        for(int i = 0; i < a.length; i++){
            String[] split = a[i][3].split(":");
            seconds = (Integer.parseInt(split[0]) * 60) + Integer.parseInt(split[1]);
            if(seconds > maior){
                maior = seconds;
                temp = i;
            }
        }
        for(int i = 0; i < a[0].length; i++){
            System.out.print(a[temp][i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[][] music = getInfo("FichaPratica07/Files/exercicio_09.csv");
        boolean exit = false;
        int option = -1;
        do{
            while(option == -1){
                System.out.println("Select an option: 1. Get Music by Category. 2. Get Music by Artist. 3. Get Music by Title. 4. Duration. 5. Song with the longest duration. 6. Exit");
                option = input.nextInt();
                if(option < 1 || option > 6){
                    option = -1;
                    System.out.println("Input a valid option.");
                }
            }
            switch (option){
                case 1:
                    getCategory(music);
                    break;
                case 2:
                    getArtist(music);
                    break;
                case 3:
                    getMusic(music);
                    break;
                case 4:
                    getTime(music);
                    break;
                case 5:
                    longestSong(music);
                    break;
                case 6:
                    exit = true;
                    break;
            }
            option = -1;
        }while(!exit);
        System.out.println("Thank you for using this program!");
    }
}

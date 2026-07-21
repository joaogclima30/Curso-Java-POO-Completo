package Tratamento_Arquivos;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class lerArquivo {
    public static void main(String[] args) {

        File file = new File ("D:\\temp\\in.txt");
        Scanner sc = null;

        try{
            sc = new Scanner(file);
            while (sc.hasNextLine()){
                System.out.println(sc.nextLine());
            }
        }
        catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        finally {
            if (sc!= null){
                sc.close();
            }
        }

    }
}

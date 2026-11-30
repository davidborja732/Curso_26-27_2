import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    static void main(String[] args) throws IOException {
        File archivo = new File("Archivos");
        File[] archivos = null;
        if (archivo.isDirectory()) {
            archivos = archivo.listFiles();
        }
        for (int i = 0; i < archivos.length; i++) {
            Scanner sc = new Scanner(archivos[i]);
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
        }
    }
}


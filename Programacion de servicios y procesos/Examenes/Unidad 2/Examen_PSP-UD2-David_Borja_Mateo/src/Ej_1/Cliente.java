package Ej_1;

import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {

    static void main() {
        Scanner scanner=new Scanner(System.in);
        try {
            Socket socket=new Socket("localhost",5000);
            System.out.println("1. Listar Videojuegos");
            System.out.println("2. Buscar Videojuegos");
            System.out.println("3. Salir");
            int opcion= scanner.nextInt();
            switch (opcion){
                case 1:
                    System.out.println("Has elegido listar videojuegos");
                    System.out.println(socket.getInputStream());
                    break;
                case 2:
                    System.out.println("Has elegido buscar videojuegos");
                    System.out.print("Dime el nombre del videojuego a buscar= ");
                    String nombre=scanner.nextLine();
                    System.out.println("Buscando el videojuego "+ nombre);

                    break;
                case 3:
                    System.out.println(socket.getInputStream());
                    break;

            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}

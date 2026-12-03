package Ej_2;

import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("1. Listar ciudades");
        System.out.println("2. Buscar ciudad");
        System.out.println("3. Salir");
        int opcion = scanner.nextInt();
        switch (opcion) {
            case 1:
                System.out.println("Has elegido listar ciudades");
                //System.out.println(socket.getInputStream());
                break;
            case 2:
                System.out.println("Has elegido buscar ciudades");
                System.out.print("Dime el nombre de la ciudad a buscar= ");
                String nombre = scanner.nextLine();
                System.out.println("Buscando la ciudad " + nombre);

                break;
            case 3:
                System.out.println("Saliendo.....");
                break;

        }
    }
}

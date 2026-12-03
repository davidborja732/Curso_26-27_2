package Ej_1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Servidor {
    int puerto=5000;
    static void main() {


        try (Socket socket=new Socket("localhost",5000)){
            System.out.println("Servidor corriendo en" +socket.getInetAddress());
            while (true){
                Serverthread cliente=new Serverthread(socket);
                System.out.println("Cliente conectado a "+cliente.socket.getInetAddress());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
    static class Serverthread extends Thread{
        Socket socket=new Socket();

        public Serverthread(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try {
                List<Videojuego> videojuegos=new ArrayList<>();
                Videojuego videojuego1=new Videojuego("Super Mario Bros","Plataformas",1984,"NES");
                Videojuego videojuego2=new Videojuego("GTA V","Accion",2013,"varias");
                Videojuego videojuego3=new Videojuego("Minecraft","Construccion",2010,"PS4");
                Videojuego videojuego4=new Videojuego("Splatoon 2","Accion",2020,"Switch");
                Videojuego videojuego5=new Videojuego("Super Mario Bros 2","Plataformas",1987,"NES");
                videojuegos.add(videojuego1);
                videojuegos.add(videojuego2);
                videojuegos.add(videojuego3);
                videojuegos.add(videojuego4);
                videojuegos.add(videojuego5);
                PrintWriter salida=new PrintWriter(socket.getOutputStream());
                InputStream opcion=socket.getInputStream();
                if (opcion.equals(1)){
                    for (int i = 0; i < videojuegos.size(); i++) {
                        salida.println(videojuegos.get(i));
                    }
                }else if (opcion.equals(2)){
                    String nombreusuario= String.valueOf(socket.getInputStream());
                    if (videojuegos.contains(nombreusuario)){
                        System.out.println("El videojuego existe");
                        for (int i = 0; i < videojuegos.size(); i++) {
                            if (videojuegos.get(i).getNombre().equals(nombreusuario)){
                                //System.out.println(videojuegos.get(i));
                                salida.println(videojuegos.get(i));
                            }
                        }
                    }else {
                        salida.println("El videojuego no existe");
                    }
                } else if (opcion.equals(3)) {
                    salida.println("Saliendo del servidor.....");
                    socket.close();
                }

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class EscribirYLeer {

    public static void main(String[] args) {

        Path archivo = Path.of("Archivos/Escritura.txt");

        try {
            // Escribir
            Files.writeString(archivo, "Mensaje guardado con Java NIO.2 \n",StandardOpenOption.CREATE,StandardOpenOption.APPEND);

            // Leer
            String contenido = Files.readString(archivo);

            System.out.println("Contenido leído:");
            System.out.println(contenido);

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
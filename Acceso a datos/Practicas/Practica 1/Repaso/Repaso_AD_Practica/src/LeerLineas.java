import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class LeerLineas {

    public static void main(String[] args) throws Exception {

        Path archivo = Path.of("Archivos/Lectura.txt");

        List<String> lineas = Files.readAllLines(archivo);

        for (String linea : lineas) {
            System.out.println(linea);
        }
    }
}

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        File archivo=new File("pedidos.csv");
        File salida=new File("datos/salida/alertas_pendientes.txt");
        List<Pedido> listapedidos=new ArrayList<>();
        Pedido pedido;
        try {
            if (Files.exists(archivo.toPath())){
                System.out.println("El fichero existe");
                List<String> lineas=Files.readAllLines(archivo.toPath());
                for (int i = 0; i < lineas.size(); i++) {
                   if (i!=0){
                       if (lineas.get(i).contains("PED-")){
                           if(lineas.get(i).contains("|")){
                               //System.out.println(lineas.get(i));
                               String[] linea=lineas.get(i).split(";");
                               //System.out.println(linea[5]);
                               List<String> productos= List.of(linea[5].replace("|","---").split("---"));
                               //System.out.println(productos);
                               pedido=new Pedido(String.valueOf(linea[0]),String.valueOf(linea[1]),String.valueOf(linea[2]),Double.valueOf(linea[3]),String.valueOf(linea[4]),productos);
                               //System.out.println(pedido);
                               listapedidos.add(pedido);
                           }else {
                               System.out.println("Un solo producto");
                               System.out.println(lineas.get(i));
                           }
                       }
                   }
                }
            }else{
                System.out.println("Archivo no existente");
            }
            //listapedidos.forEach(System.out::println);

            // Apartado 2
            System.out.println("Consulta 1");
            listapedidos.stream().collect(Collectors.groupingBy(pedido1 -> pedido1.getCATEGORIA())).forEach((s, pedidos) -> System.out.println(s+" acumula en total "+pedidos.stream().mapToDouble(pedido1 -> pedido1.getIMPORTE()).sum()+"€"));
            System.out.println("Consulta 2");
            long pedidosfunda=listapedidos.stream().filter(pedido1 -> pedido1.getARTICULOS().contains("Funda Silicona")).count();
            System.out.println("Hay "+pedidosfunda+" pedido/s que contienen una Funda Silicona");
            System.out.println("Consulta 3");
            listapedidos.stream().filter(pedido1 -> Objects.equals(pedido1.getCATEGORIA(), "Electrónica")).filter(pedido1 -> pedido1.getIMPORTE()>150).sorted((o1, o2) -> Double.compare(o2.getIMPORTE(),o1.getIMPORTE())).forEach(pedido1 -> System.out.println(pedido1.ID_PEDIDO+" "+pedido1.getCLIENTE()+" "+pedido1.getIMPORTE()));
            System.out.println("Consulta 4");
            Boolean consulta4= listapedidos.stream().filter(pedido1 -> pedido1.getESTADO().equals("CANCELADO")).filter(pedido1 -> pedido1.getIMPORTE()>100).isParallel();
            System.out.println("¿Hay pedidos cuyo estado es cancelado y su importe es mayor a 100? "+consulta4);



            // Apartado 3
            List<Pedido> Pendientes=listapedidos.stream().filter(pedido1 -> Objects.equals(pedido1.getESTADO(), "PENDIENTE")).filter(pedido1 -> pedido1.getIMPORTE()>100).toList();
            for (int i = 0; i < Pendientes.size(); i++) {
                //System.out.println(Pendientes.get(i));
                Files.writeString(salida.toPath(),String.valueOf(Pendientes.get(i).CLIENTE)+" -> "+String.valueOf(Pendientes.get(i).ID_PEDIDO)+" ("+String.valueOf(Pendientes.get(i).IMPORTE)+"€)"+"\n", StandardOpenOption.CREATE,StandardOpenOption.APPEND);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
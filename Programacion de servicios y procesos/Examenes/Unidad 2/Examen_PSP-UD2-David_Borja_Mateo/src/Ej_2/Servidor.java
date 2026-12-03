package Ej_2;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Servidor {
    int puerto=6000;
    static void main() {
        List<String> listaciudades=List.of("Teruel","Huesca","Zaragoza","Sevilla","Madrid");
        List<Ciudad> ciudades=new ArrayList<>();
        Ciudad ciudadlista;
        Random random= new Random();
        for (int i = 0; i < listaciudades.size(); i++) {
            Double maxima= (double) random.nextInt(25,35);
            Double minima= (double) random.nextInt(1,24);
            Double actual= (double) random.nextInt(1,23);
            ciudadlista = new Ciudad(listaciudades.get(i),actual,minima,maxima);
            ciudades.add(ciudadlista);
        }
        ciudades.forEach(System.out::println);

    }
}

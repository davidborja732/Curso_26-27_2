package Ej_1;

import javax.print.DocFlavor;

public class Videojuego {
    String nombre;
    String plataforma;
    int ano_lanzamiento;
    String genero;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getAno_lanzamiento() {
        return ano_lanzamiento;
    }

    public void setAno_lanzamiento(int ano_lanzamiento) {
        this.ano_lanzamiento = ano_lanzamiento;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public Videojuego() {
    }

    public Videojuego(String nombre, String genero, int ano_lanzamiento, String plataforma) {
        this.nombre = nombre;
        this.genero = genero;
        this.ano_lanzamiento = ano_lanzamiento;
        this.plataforma = plataforma;
    }

    @Override
    public String toString() {
        return "Videojuego{" +
                "nombre='" + nombre + '\'' +
                ", plataforma='" + plataforma + '\'' +
                ", ano_lanzamiento=" + ano_lanzamiento +
                ", genero='" + genero + '\'' +
                '}';
    }
}

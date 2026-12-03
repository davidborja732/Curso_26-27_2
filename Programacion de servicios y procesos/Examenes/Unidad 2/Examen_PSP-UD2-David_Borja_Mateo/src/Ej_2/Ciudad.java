package Ej_2;

public class Ciudad {
    String nombre;
    Double temperatura_actual;
    Double temperatura_minima;
    Double temperatura_maxima;

    public Ciudad() {
    }

    public Ciudad(String nombre, Double temperatura_actual, Double temperatura_minima, Double temperatura_maxima) {
        this.nombre = nombre;
        this.temperatura_actual = temperatura_actual;
        this.temperatura_minima = temperatura_minima;
        this.temperatura_maxima = temperatura_maxima;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getTemperatura_actual() {
        return temperatura_actual;
    }

    public void setTemperatura_actual(Double temperatura_actual) {
        this.temperatura_actual = temperatura_actual;
    }

    public Double getTemperatura_minima() {
        return temperatura_minima;
    }

    public void setTemperatura_minima(Double temperatura_minima) {
        this.temperatura_minima = temperatura_minima;
    }

    public Double getTemperatura_maxima() {
        return temperatura_maxima;
    }

    public void setTemperatura_maxima(Double temperatura_maxima) {
        this.temperatura_maxima = temperatura_maxima;
    }

    @Override
    public String toString() {
        return "Ciudad{" +
                "nombre='" + nombre + '\'' +
                ", temperatura_actual=" + temperatura_actual +
                ", temperatura_minima=" + temperatura_minima +
                ", temperatura_maxima=" + temperatura_maxima +
                '}';
    }
}

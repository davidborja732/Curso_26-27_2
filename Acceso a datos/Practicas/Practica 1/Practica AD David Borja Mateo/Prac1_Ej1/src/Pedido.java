import java.util.List;

public class Pedido {
    String ID_PEDIDO;
    String CLIENTE;
    String CATEGORIA;
    Double IMPORTE;
    String ESTADO;
    List<String> ARTICULOS;

    @Override
    public String toString() {
        return "Pedido{" +
                "ID_PEDIDO=" + ID_PEDIDO +
                ", CLIENTE='" + CLIENTE + '\'' +
                ", CATEGORIA='" + CATEGORIA + '\'' +
                ", IMPORTE=" + IMPORTE +
                ", ESTADO='" + ESTADO + '\'' +
                ", ARTICULOS=" + ARTICULOS +
                '}';
    }



    public Pedido() {
    }

    public Pedido(String ID_PEDIDO, String CLIENTE, String CATEGORIA, Double IMPORTE, String ESTADO, List<String> ARTICULOS) {
        this.ID_PEDIDO = ID_PEDIDO;
        this.CLIENTE = CLIENTE;
        this.CATEGORIA = CATEGORIA;
        this.IMPORTE = IMPORTE;
        this.ESTADO = ESTADO;
        this.ARTICULOS = ARTICULOS;
    }

    public String getID_PEDIDO() {
        return ID_PEDIDO;
    }

    public void setID_PEDIDO(String ID_PEDIDO) {
        this.ID_PEDIDO = ID_PEDIDO;
    }

    public List<String> getARTICULOS() {
        return ARTICULOS;
    }

    public void setARTICULOS(List<String> ARTICULOS) {
        this.ARTICULOS = ARTICULOS;
    }

    public String getESTADO() {
        return ESTADO;
    }

    public void setESTADO(String ESTADO) {
        this.ESTADO = ESTADO;
    }

    public Double getIMPORTE() {
        return IMPORTE;
    }

    public void setIMPORTE(Double IMPORTE) {
        this.IMPORTE = IMPORTE;
    }

    public String getCATEGORIA() {
        return CATEGORIA;
    }

    public void setCATEGORIA(String CATEGORIA) {
        this.CATEGORIA = CATEGORIA;
    }

    public String getCLIENTE() {
        return CLIENTE;
    }

    public void setCLIENTE(String CLIENTE) {
        this.CLIENTE = CLIENTE;
    }
}

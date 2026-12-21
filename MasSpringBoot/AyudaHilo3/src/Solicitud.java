public class Solicitud {

    private String id;
    private String tipo;
    private int cantidad;

    public Solicitud(String id,String tipo, int cantidad) {
        this.cantidad = cantidad;
        this.id = id;
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getId() {
        return id;
    }
}

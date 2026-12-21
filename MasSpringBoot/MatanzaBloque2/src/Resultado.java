public class Resultado {

    String id;
    private String producto;
    private int unidades;
    private boolean completado;

    public Resultado(String id, String producto, int unidades, boolean completado) {
        this.id = id;
        this.producto = producto;
        this.unidades = unidades;
        this.completado = completado;
    }

    public String getId() {
        return id;
    }

    public String getProducto() {
        return producto;
    }

    public int getUnidades() {
        return unidades;
    }

    public boolean isCompletado() {
        return completado;
    }
}

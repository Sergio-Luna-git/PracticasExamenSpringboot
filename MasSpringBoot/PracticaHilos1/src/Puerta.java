
public class Puerta implements Runnable{

    private String nombre;
    private String[] lecturas;
    private RegistroEntradas registro;

    public Puerta(String nombre, String[] lecturas, RegistroEntradas registro ) {
        this.nombre = nombre;
        this.lecturas = lecturas;
        this.registro = registro;

    }

    @Override
    public void run() {
        for (String codigo: lecturas) {
            String estado = registro.registrar(codigo);
            System.out.println( nombre + "|" + codigo + "| Estado: " + estado);
        }
    }

}

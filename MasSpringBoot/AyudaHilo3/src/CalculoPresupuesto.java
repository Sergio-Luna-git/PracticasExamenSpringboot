import java.util.concurrent.Callable;

public class CalculoPresupuesto implements Callable<Resultado> {

    private Solicitud solicitud;

    public CalculoPresupuesto(Solicitud solicitud) {
        this.solicitud = solicitud;
    }

    public Solicitud getSolicitud() {
        return solicitud;
    }

    @Override
    public Resultado call() throws Exception {
        if (solicitud.getCantidad() <= 0) {
            throw new IllegalArgumentException("Cantidad inálida para " +
                    solicitud.getId());
            }
        int precioUnidad;
        if (solicitud.getTipo().equalsIgnoreCase("Sencilla")) {
            precioUnidad = 8;
        } else {
            precioUnidad = 14;
        }
        int importe = precioUnidad * solicitud.getCantidad();
        boolean aceptada = importe <= 100;
        return new Resultado(solicitud.getId(), importe, aceptada);
    }
}

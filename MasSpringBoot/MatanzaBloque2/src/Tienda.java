import java.util.concurrent.Callable;

public class Tienda implements Callable<Resultado> {

    //procesar pedidos en pararelo sin vender mas de las unidades de stocl
    private Inventario inventario;
    private Pedidos pedido;

    public Tienda(Inventario inventario, Pedidos pedido) {
        this.inventario = inventario;
        this.pedido = pedido;
    }

    @Override
    public Resultado call() throws Exception {
        boolean reservado;
        reservado = inventario.reservar(pedido.getProducto(), pedido.getUnidades());
        if (reservado) {
            Thread.sleep(200);
            return new Resultado(pedido.getId(), pedido.getProducto(),
                    pedido.getUnidades(), true);
        } else {
            return new Resultado(pedido.getId(), pedido.getProducto(),
                    pedido.getUnidades(), false);
        }
    }


}

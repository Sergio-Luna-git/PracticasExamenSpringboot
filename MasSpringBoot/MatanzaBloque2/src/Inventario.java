import java.util.HashMap;
import java.util.Map;

public class Inventario {

    private final Map<String, Integer> stock = new HashMap<>(Map.of(
            "TEC", 6,
            "RAT", 5
            ));

    public Map<String, Integer> getStock() {
        return stock;
    }

    synchronized boolean reservar(String producto, int unidades) {
        if (!stock.containsKey(producto)) {
            throw new IllegalArgumentException( "El producto no coincide con" +
                    " ninguno en stock");
        } else if (unidades <= 0) {
            throw new IllegalArgumentException("Cantidad inválida");
        }
        if (stock.get(producto) >= unidades) {
            stock.put(producto, stock.get(producto) - unidades);
            return true;
        } else {
            return false;
        }

    }

}

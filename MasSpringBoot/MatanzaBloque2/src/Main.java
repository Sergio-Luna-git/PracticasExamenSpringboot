import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){
        int completados = 0;
        int rechazados = 0;
        int errores = 0;
        ExecutorService pool = Executors.newFixedThreadPool(3);
        Inventario inventario = new Inventario();
        List<Future<Resultado>> futuros = new ArrayList<>();
        Pedidos[] pedidos = {
                new Pedidos("PED-01","TEC", 4),
                new Pedidos("PED-02", "TEC", 4),
                new Pedidos("PED-03", "RAT", 2),
                new Pedidos("PED-04", "RAT", 3),
                new Pedidos("PED-05", "RAT", 0),
                new Pedidos("PED-06", "XXX", 1)
        };

        for (Pedidos p: pedidos) {
            Future<Resultado> ticket = pool.submit(new Tienda(inventario, p));
            futuros.add(ticket);
            }


        try {
                for (Future<Resultado> f: futuros ) {
                    try {
                        Resultado r = f.get();
                        if (r.isCompletado()){
                            completados++;
                        } else {
                            rechazados++;
                        }
                    } catch (ExecutionException e) {
                        e.printStackTrace();
                        errores++;
                    }
                }

        } catch (InterruptedException e ){
            e.printStackTrace();
            Thread.currentThread().interrupt();
        }

        System.out.println("===========RESUMEN==============");
        System.out.println("Pedidos completados: " + completados);
        System.out.println("Pedidos rechazados: " + rechazados);
        System.out.println("Pedidos con errores: " + errores);

        System.out.println("Stocl final TEC: " + inventario.getStock().get("TEC"));
        System.out.println("Stock final RAT: " + inventario.getStock().get("RAT"));

        pool.shutdown();


    }

}

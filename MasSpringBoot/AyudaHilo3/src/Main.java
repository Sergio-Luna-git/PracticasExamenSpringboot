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

        ExecutorService pool = Executors.newFixedThreadPool(2);
        List<Future<Resultado>> futuros = new ArrayList<>();
        Solicitud[] solicitudes = {
                new Solicitud("P01", "Sencilla", 3 ),
                new Solicitud("P02", "Compleja", 8),
                new Solicitud("P03", "Compleja", 0),
                new Solicitud("P04", "Compleja", 5)
        };

        for ( Solicitud s: solicitudes) {
            Future<Resultado> ticket = pool.submit(new CalculoPresupuesto(s));
            futuros.add(ticket);
        }
        int aceptados = 0;
        int rechazados = 0;
        int errores = 0;
        int totalAceptado = 0;
        for (Future<Resultado> f: futuros) {
            try {
                Resultado r = f.get();
                if (r.getDecision()) {
                    aceptados++;
                    totalAceptado += r.getImporte();
                    System.out.println("Importe: " + r.getImporte());
                } else {
                    rechazados++;
                }
            } catch (ExecutionException e) {
                errores++;
                System.out.println(e.getCause().getMessage());
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }
        pool.shutdown();
        System.out.println(aceptados);
        System.out.println(rechazados);
        System.out.println(errores);
        System.out.println(totalAceptado);

    }

}

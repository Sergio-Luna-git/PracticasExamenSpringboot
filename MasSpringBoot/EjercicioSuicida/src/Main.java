import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    loteCompleto();
    cancelacionColaVacia();


    }

    public static void loteCompleto() {
        BlockingQueue<Muestra> cola = new ArrayBlockingQueue<>(2);
        Muestra[] muestras = {
                new Muestra("M01", "Normal"),
                new Muestra("M02", "Urgente"),
                new Muestra("M03", "Normal"),
                new Muestra("M04", "Urgente"),
                new Muestra("M05", "Normal")
        };
        Recepcion recepcion = new Recepcion(cola, muestras);
        Thread HiloRecepcion = new Thread( recepcion, "Recepcion");

        Tecnico tecnico1 = new Tecnico(cola);
        Thread HiloTecnico1 = new Thread(tecnico1, "Hilo-Tecnico1");

        Tecnico tecnico2 = new Tecnico(cola);
        Thread HiloTecnico2 = new Thread(tecnico2, "Hilo-Tecnico2");

        HiloRecepcion.start();
        HiloTecnico1.start();
        HiloTecnico2.start();

        try {
            HiloRecepcion.join();
            HiloTecnico1.join();
            HiloTecnico2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void cancelacionColaVacia() {
        BlockingQueue<Muestra> muestras = new ArrayBlockingQueue<>(2);
        Tecnico tecnico1 = new Tecnico(muestras);
        Thread hiloTecnico1 = new Thread(tecnico1, "HiloTecnico1");

        Tecnico tecnico2 = new Tecnico(muestras);
        Thread hiloTecnico2 = new Thread(tecnico2, "HiloTecnico2");

        hiloTecnico1.start();
        hiloTecnico2.start();
        hiloTecnico1.interrupt();
        hiloTecnico2.interrupt();
        try {
            hiloTecnico1.join();
            hiloTecnico2.join();

        }catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

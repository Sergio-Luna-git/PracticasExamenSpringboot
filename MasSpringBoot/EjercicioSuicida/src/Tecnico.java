import java.util.concurrent.BlockingQueue;

public class Tecnico implements Runnable{


    private BlockingQueue<Muestra> cola;

    public Tecnico (BlockingQueue<Muestra> cola) {
        this.cola = cola;
    }

    @Override
    public void run() {
        try {

            while (true){

                Muestra m = cola.take();
                if (m.getId().equals("FIN")) {
                    System.out.println("Fin de cola debido a: " +
                            Thread.currentThread().getName());
                    break;
                }
                    System.out.println(Thread.currentThread().getName() + "|" +
                            m.getId() + "|" + m.getPrioridad());

            }
        } catch (InterruptedException e) {
            System.out.println("El hilo: " + Thread.currentThread().getName() + " fué interrumpido");
        }
    }
}

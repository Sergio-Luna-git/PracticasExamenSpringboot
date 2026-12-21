import java.util.concurrent.BlockingQueue;

public class Recepcion implements Runnable {


    private BlockingQueue<Muestra> cola;
    private Muestra[] muestras;

    public Recepcion(BlockingQueue<Muestra> cola, Muestra[] muestras) {
        this.cola = cola;
        this.muestras = muestras;
    }


    @Override
    public void run() {
        try {
            for ( int i = 0 ; i < muestras.length ; i++ ) {
                cola.put(muestras[i]);
            }
            cola.put(new Muestra("FIN", null));
            cola.put(new Muestra("FIN", null));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }
}

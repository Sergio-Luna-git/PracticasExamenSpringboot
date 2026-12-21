//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    RegistroEntradas registro = new RegistroEntradas();
    String[] lecturasNorte = {"E01" , "E03" , "E02" , "X99"};
    String[] lecturaSur = {"E03" , "E04" , "E01" , "E05"};

    Puerta tareaNorte = new Puerta("Norte", lecturasNorte, registro);
    Thread hiloNorte = new Thread(tareaNorte, "Hilo-Norte");

    Puerta tareaSur = new Puerta("Sur", lecturaSur, registro);
    Thread hiloSur = new Thread(tareaSur, "Hilo-Sur");

    hiloNorte.start();
    hiloSur.start();

    try {
        hiloNorte.join();
        hiloSur.join();
    } catch (InterruptedException e) {
        e.printStackTrace();
    }
    
    int duplicadas = registro.getDuplicadas();
    int admitidas = registro.getAdmitidas();
    int invalidas = registro.getInvalidas();
    System.out.println("Duplicadas: " + duplicadas);
    System.out.println("Admitidas: " + admitidas);
    System.out.println("Invalidas: " + invalidas);

    }
}

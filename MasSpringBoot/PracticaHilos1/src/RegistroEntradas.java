import java.util.HashSet;
import java.util.Set;

public class RegistroEntradas {

    private Set<String> validos;
    private Set<String> admitidos;
    private int admitidas;
    private int duplicadas;
    private int invalidas;

    public RegistroEntradas(){
        admitidos = new HashSet<>();
        validos = new HashSet<>();
        validos.add("E01");
        validos.add("E02");
        validos.add("E03");
        validos.add("E04");
        validos.add("E05");
    }

    public boolean esValido(String codigo) {
        return validos.contains(codigo);
    }

    public synchronized String registrar(String codigo) {
        if (!esValido(codigo)) {
            invalidas++;
            return "Inválida";
        } else {
            if (admitidos.add(codigo)){
                admitidas++;
                return "Admitida";
            } else {
                duplicadas++;
                return "Duplicada";
            }
        }
    }

    public synchronized int getAdmitidas() {
        return admitidas;
    }
    public synchronized int getDuplicadas() {
        return duplicadas;
    }

    public synchronized int getInvalidas(){
        return invalidas;
    }
}

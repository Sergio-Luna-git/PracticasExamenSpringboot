public class Resultado {

    private String identificador;
    private int importe;
    private boolean decision;

    public Resultado(String identificador, int importe, boolean decision) {
        this.identificador = identificador;
        this.importe = importe;
        this.decision = decision;
    }

    public String getIdentificador() {
        return identificador;
    }

    public int getImporte() {
        return importe;
    }

    public boolean getDecision() {
        return decision;
    }
}

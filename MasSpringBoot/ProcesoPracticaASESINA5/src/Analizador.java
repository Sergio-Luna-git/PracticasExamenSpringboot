public class Analizador {
    public static void main(String[] args){

        for (String c: args){
            boolean valido = c.matches("^ACC\\d{3}$");
            if (valido) {
                System.out.println( c + " | VALIDO");
            } else {
                System.out.println( c + " | inVALIDO");
            }
        }
    }


}

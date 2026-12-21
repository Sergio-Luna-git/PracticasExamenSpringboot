import java.awt.font.FontRenderContext;
import java.io.*;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main{
    public static void main(String[] args) throws IOException, InterruptedException {
        int codigoSalida;

        List<String> comando = new ArrayList<>();
        String[] codigos = { "ACC123", "ACC456", "ABC123",
                "ACC12A", "ACC12A", "ACC12", "ACC 23"};
        comando.add("java");
        comando.add("-cp");
        comando.add("out/prodution/ProcesoPracticaASESINA5");
        comando.add("Analizador");
        for (String c: codigos){
            comando.add(c);
        }

        ProcessBuilder pb = new ProcessBuilder(comando);
        pb.redirectErrorStream(true);

        Process proceso = pb.start();

        BufferedReader br = new BufferedReader(
                new InputStreamReader(proceso.getInputStream())
        );
        String linea;
        while ((linea = br.readLine()) != null){
            System.out.println(linea);
        }

        codigoSalida = proceso.waitFor();
        System.out.println("Codigo de salida: " + codigoSalida);


    }
}
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Random;
import java.util.Locale;

public class GeneradorDataset {

    public static void main(String[] args) {
        File archivo = new File("salarios.txt");
        Random random = new Random();
        
        String[] rangos = {"asistente", "asociado", "titular"};

        try (PrintWriter output = new PrintWriter(archivo)) {
            for (int i = 1; i <= 1000; i++) {
                String rango = rangos[random.nextInt(rangos.length)];
                double salario = 0.0;

                switch (rango) {
                    case "asistente":
                        salario = 50000 + (random.nextDouble() * 30000);
                        break;
                    case "asociado":
                        salario = 60000 + (random.nextDouble() * 50000);
                        break;
                    case "titular":
                        salario = 75000 + (random.nextDouble() * 55000);
                        break;
                }

                output.printf(Locale.US, "Nombre%d Apellido%d %s %.2f\n", i, i, rango, salario);
            }
            
            System.out.println("El archivo 'salarios.txt' se ha generado exitosamente con 1,000 registros.");
            
        } catch (FileNotFoundException e) {
            System.err.println("Ocurrió un error al intentar crear el archivo: " + e.getMessage());
        }
    }
}
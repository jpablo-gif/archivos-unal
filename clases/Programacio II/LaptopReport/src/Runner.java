import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.List;

public class Runner {

    public static void main(String[] args) {

        if (args.length < 1) {
            System.out.println("Uso:");
            System.out.println("java Runner <archivo_csv> [archivo_salida]");
            return;
        }

        String inputFile = args[0];

        PrintWriter out = null;

        try {

            /*
             * Si el usuario especifica un archivo de salida,
             * el reporte se escribe allí.
             * En caso contrario, se usa la salida estándar.
             */
            if (args.length >= 2) {
                out = new PrintWriter(args[1]);
            } else {
                out = new PrintWriter(System.out);
            }

            /*
             * Lectura de laptops desde el archivo CSV.
             */
            LaptopReader reader = new LaptopReader();

            List<Laptop> laptops = reader.readLaptops(inputFile);

            /*
             * Generación del reporte.
             */
            LaptopReport report = new LaptopReport();

            report.generateReport(laptops, out);

            out.flush();

            /*
             * Mensaje adicional únicamente cuando
             * se genera archivo de salida.
             */
            if (args.length >= 2) {
                System.out.println("Reporte generado correctamente en: " + args[1]);
            }

        } catch (FileNotFoundException e) {

            System.out.println("Error: no se pudo encontrar o crear el archivo.");
            System.out.println(e.getMessage());

        } catch (Exception e) {

            System.out.println("Error inesperado:");
            System.out.println(e.getMessage());

        } finally {

            /*
             * No cerrar System.out.
             */
            if (out != null && args.length >= 2) {
                out.close();
            }
        }
    }
}

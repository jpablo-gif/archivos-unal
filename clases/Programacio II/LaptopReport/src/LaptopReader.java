import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LaptopReader {

    /*
     * Lee todas las laptops desde el archivo CSV.
     */
    public List<Laptop> readLaptops(String filename)
            throws FileNotFoundException {

        List<Laptop> laptops = new ArrayList<>();

        Scanner fileScanner = createScanner(filename);

        skipHeader(fileScanner);

        while (fileScanner.hasNextLine()) {

            String line = fileScanner.nextLine();

            Laptop laptop = parseLaptop(line);

            laptops.add(laptop);
        }

        fileScanner.close();

        return laptops;
    }

    /*
     * Crea un Scanner para leer el archivo.
     */
    private Scanner createScanner(String filename)
            throws FileNotFoundException {

        File file = new File(filename);

        return new Scanner(file);
    }

    /*
     * Omite la línea de encabezado.
     */
    private void skipHeader(Scanner scanner) {

        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
    }

    /*
     * Convierte una línea CSV en un objeto Laptop.
     */
    private Laptop parseLaptop(String line) {

        String[] tokens = splitCSVLine(line);

        String brand = parseBrand(tokens);
        String model = parseModel(tokens);
        double basePrice = parseBasePrice(tokens);
        int ramGB = parseRamGB(tokens);
        int ssdGB = parseSsdGB(tokens);
        double weightKg = parseWeightKg(tokens);
        int batteryWh = parseBatteryWh(tokens);

        return new Laptop(
                brand,
                model,
                basePrice,
                ramGB,
                ssdGB,
                weightKg,
                batteryWh
        );
    }

    /*
     * Divide una línea CSV.
     */
    private String[] splitCSVLine(String line) {
        return line.split(",");
    }

    /*
     * Métodos de extracción de atributos.
     */

    private String parseBrand(String[] tokens) {
        return tokens[0];
    }

    private String parseModel(String[] tokens) {
        return tokens[1];
    }

    private double parseBasePrice(String[] tokens) {
        return Double.parseDouble(tokens[2]);
    }

    private int parseRamGB(String[] tokens) {
        return Integer.parseInt(tokens[3]);
    }

    private int parseSsdGB(String[] tokens) {
        return Integer.parseInt(tokens[4]);
    }

    private double parseWeightKg(String[] tokens) {
        return Double.parseDouble(tokens[5]);
    }

    private int parseBatteryWh(String[] tokens) {
        return Integer.parseInt(tokens[6]);
    }
}
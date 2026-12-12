import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class CarsReader {
    private String fileName;
    private CarInfo[] cars;
    private int numberOfCars;

    public CarsReader(String fileName) {
        this.fileName = fileName;
        this.numberOfCars = 0;
        this.cars = new CarInfo[100];
    }
    
    public void readingData() {
        File inFile = new File(this.fileName);
        try {
            Scanner in = new Scanner(inFile);
            readRecords(in);
            in.close();
        } catch (FileNotFoundException e) {
            System.err.println("No se encontró el archivo: " + fileName);
            System.exit(0);
        }
    }
    
    // Método para leer los registros del archivo
    private void readRecords(Scanner in) {
        while (in.hasNextLine()) {
            String linea = in.nextLine();
            
            // Saltar líneas vacías
            if (linea.trim().isEmpty()) {
                continue;
            }
            
            String[] partes = linea.split(",");
            
            // Verificar que la línea tenga al menos 4 elementos
            if (partes.length >= 4) {
                try {
                    String brand = partes[0].trim();
                    String id = partes[1].trim();
                    int model = Integer.parseInt(partes[2].trim());
                    LocalDate lastVisit = LocalDate.parse(partes[3].trim());
                    
                    // Crear el objeto CarInfo
                    CarInfo car = new CarInfo(brand, id, model, lastVisit);
                    
                    // Validar que el ID sea correcto antes de guardar
                    if (car.validId()) {
                        cars[numberOfCars] = car;
                        numberOfCars++;
                    } else {
                        System.err.println("ID inválido en línea: " + linea);
                    }
                    
                } catch (NumberFormatException e) {
                    System.err.println("Error: Modelo no es un número válido en línea: " + linea);
                } catch (DateTimeParseException e) {
                    System.err.println("Error: Fecha no tiene formato válido (YYYY-MM-DD) en línea: " + linea);
                } catch (Exception e) {
                    System.err.println("Error al procesar línea: " + linea);
                }
            } else {
                System.err.println("Línea con formato incorrecto (se esperan 4 campos): " + linea);
            }
        }
    }
    
    // Método para mostrar todos los coches
    public void mostrarCars() {
        if (numberOfCars == 0) {
            System.out.println("No hay coches registrados.");
            return;
        }
        
        System.out.println("=== LISTA DE COCHES ===");
        for (int i = 0; i < numberOfCars; i++) {
            System.out.println((i + 1) + ". " + cars[i]);
        }
        System.out.println("Total: " + numberOfCars + " coches");
    }
    
    // Método para buscar un coche por ID
    public CarInfo buscarPorId(String id) {
        for (int i = 0; i < numberOfCars; i++) {
            if (cars[i].getId().equals(id)) {
                return cars[i];
            }
        }
        return null;
    }
    
    // Método para obtener el número de coches
    public int getNumberOfCars() {
        return numberOfCars;
    }
    
    // Método para obtener el arreglo de coches
    public CarInfo[] getCars() {
        return cars;
    }
    
    // Método para obtener un coche en una posición específica
    public CarInfo getCarAt(int index) {
        if (index >= 0 && index < numberOfCars) {
            return cars[index];
        }
        return null;
    }
}
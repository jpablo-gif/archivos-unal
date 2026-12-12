public class Main {
    public static void main(String[] args) {
        // Crear el lector de archivos
        CarsReader reader = new CarsReader("carros.txt");
        
        // Leer los datos
        reader.readingData();
        
        // Mostrar todos los coches
        reader.mostrarCars();
        
        // Buscar un coche específico
        System.out.println("\n=== BÚSQUEDA POR ID ===");
        CarInfo coche = reader.buscarPorId("ABC-123");
        if (coche != null) {
            System.out.println("Coche encontrado: " + coche);
            System.out.println("Días desde última visita: " + coche.DaysFromLastVisit());
        } else {
            System.out.println("Coche no encontrado");
        }
        
        // Mostrar estadísticas
        System.out.println("\n=== ESTADÍSTICAS ===");
        System.out.println("Total de coches: " + reader.getNumberOfCars());
        
        // Mostrar el primer coche
        CarInfo primerCoche = reader.getCarAt(0);
        if (primerCoche != null) {
            System.out.println("Primer coche: " + primerCoche);
        }
    }
}
import java.util.ArrayList;
import java.util.Scanner;
public class Runner{
    public static void main(String[] args) {
        CatalogoSillas catalogo = new CatalogoSillas("sillas.txt");
        catalogo.readingData();

        Scanner scanner = new Scanner(System.in);
        char opcion;

        do {
            System.out.println("\n=== FABRICA DE SILLAS ===\n");
            System.out.println("para ver sillas por categoria, digite c \n");
            System.out.println("para ver que sillas salen del catalogo,digite s\n");
            System.out.println("para terminar, digite t\n");
            System.out.println("¿Qué opción desea?\n");
            opcion = scanner.nextLine().toLowerCase().charAt(0);
            switch (opcion) {
                case 'c':
                    mostrarMenuCategorias(scanner, catalogo.getSillas());
                    break;
                case 's':
                    mostrarSillasARemover(catalogo.getSillas());
                    break;
                case 't':
                    System.out.println("!Hasta luego¡");
                    break;
                default:
                    System.err.println("Opcion no válida");;
            }  
            
        } while (opcion != 't');
        scanner.close();
    }
    private static void mostrarMenuCategorias(Scanner scanner, ArrayList<Silla> sillas){
        char opcion;
        do{
            System.out.println("\n=== VER SILLAS POR CATEGORÍA ===\n");
            System.out.println("Para ver sillas presidenciales, digite p\n");
            System.out.println("Para ver sillas gerenciales, digite g\n");
            System.out.println("Para ver sillas secretariales, digite s\n");
            System.out.println("Para ver sillas tandem, digite t\n");
            System.out.println("Para ver sillas de ruedas, digite r\n");
            System.out.println("Para terminar, digite f\n");
            System.out.print("¿Qué opción desea?\n");

            opcion = scanner.nextLine().toLowerCase().charAt(0);
            switch(opcion){
                case 'p':
                    mostrarPorCategorias(sillas, "presidencial");
                    break;
                case 'g':
                    mostrarPorCategorias(sillas, "gerencial");
                    break;
                case 's':
                    mostrarPorCategorias(sillas, "secretarial");
                    break;
                case 't':
                    mostrarPorCategorias(sillas, "tandem");
                    break;
                case 'r':
                    mostrarPorCategorias(sillas, "ruedas");
                    break;
                case 'f':
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("opcion no valida");

            }

        }while(opcion != 'f');
    }
    private  static void mostrarPorCategorias(ArrayList<Silla> sillas, String categoria){
        System.out.println("\n=== SILLAS "+ categoria.toUpperCase() + " ===");
        boolean encontrado = false;
    
    for(Silla s: sillas){
        String nombreClase =s.getClass().getSimpleName().toLowerCase();
        if(nombreClase.equals(categoria)){
            System.out.println(s);
            encontrado =true;
        }
    }
    if (!encontrado){
        System.out.println("No hay sillas de esta categoria.");
    }
}
private static void mostrarSillasARemover(ArrayList<Silla> sillas){
    System.out.println("\n=== SILLAS QUE SALEN DEL CATALOGO==");

    for (Silla s: sillas){
        String status;
        
        if(s instanceof Removible){
            Removible r = (Removible) s;
            status = r.removerDelCatalogo() ? "Remover":"Mantener";
        }else{
            status = "Mantener (nunca se remueve)";
        }
        System.out.println(s.referencia + ", "+status);
    }
}
}
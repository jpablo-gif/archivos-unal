import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class TextReader {
    
    public static void main(String[] args) {
        File inFile = new File("untxt.txt");
        
        try {
            Scanner in = new Scanner(inFile);
            readRecords(in);
            in.close();
        } catch (FileNotFoundException e) {
            System.err.println("No se encontró el archivo");
            e.printStackTrace();
        }
    }
    
    // Método que procesa los registros del archivo
    public static void readRecords(Scanner in) {
        while (in.hasNextLine()) {
            System.out.println(in.nextLine());
        }
    }
}
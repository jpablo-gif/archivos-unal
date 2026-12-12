import java.io.FileWriter;
import java.io.IOException;

public class WriteToFile{
    public static void main(String[] args){
        try{
            FileWriter myWriter = new FileWriter("C:\\Users\\alef2\\Videos\\Captures\\NoSoyUnArchivo.txt");
            myWriter.write("Tratame serio papi");
            myWriter.close();
            System.out.println("se escribio.");
        }catch(IOException e){
            System.out.println("no se escribio.");
            e.printStackTrace();
        }
    }
}
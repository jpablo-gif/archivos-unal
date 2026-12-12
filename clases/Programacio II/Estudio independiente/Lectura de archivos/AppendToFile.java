import java.io.FileWriter;
import java.io.IOException;

public class AppendToFile{
    public static void main(String[] args){
        try(FileWriter myWriter= new FileWriter("NoSoyUnArchivo.txt",true)){
            myWriter.write("\nyo soy batman");
            System.out.println("si se pudo");
        }catch (IOException e){
            System.out.println("culpa suya papi");
            e.printStackTrace();
        }
    }
}
import java.io.FileWriter;
import java.io.IOException;

public class WriteToFile2{
    public static void main(String[] args){
        try(FileWriter myWriter = new FileWriter("NoSoyUnArchivo.txt")){
            myWriter.write("la gallina curuleca puso");
            for (int i=0; i<50;i++){
                myWriter.write(" "+i);
            }
            myWriter.write("huevos");
        }catch(IOException e){
            System.out.println("error papi");
            e.printStackTrace();
        }
    }
}
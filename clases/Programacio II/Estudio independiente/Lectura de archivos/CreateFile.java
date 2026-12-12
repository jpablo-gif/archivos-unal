import java.io.File;
import java.io.IOException;

public class CreateFile{
    public static void main(String[] args){
        try{
            File archivo = new File("C:\\Users\\alef2\\Videos\\Captures\\NoSoyUnArchivo.txt");
            if(archivo.createNewFile()){
                System.out.println("archivo creado papi: "+archivo.getName());
            }else{
                System.out.println("el archivo ya existe papi");
            }
        }catch (IOException e){
            System.out.println("error papi");
            e.printStackTrace();
        }
    }
}
import java.io.File;

public class DelateFile{
    public static void main(String[] args){
        File F = new File("C:\\Users\\alef2\\Videos\\Captures\\NoSoyUnArchivo.txt");
        if (F.delete()){
            System.out.println("Deleted the file: " + F.getName());
        }else{
         System.out.println("Failed to delete the file.");

        }
    }
}
import java.io.File;

public class GetFileInfo{
    public static void main(String[] args){
        File myObj = new File("NoSoyUnArchivo.txt");
        if(myObj.exists()){
            System.out.println("File name: "+ myObj.getName());
            System.out.println("File name: "+ myObj.getAbsolutePath());
            System.out.println("escribible : "+ myObj.canWrite());
            System.out.println("reaable: "+ myObj.canRead());
            System.out.println("longitud: "+ myObj.length());
        }
    }
}
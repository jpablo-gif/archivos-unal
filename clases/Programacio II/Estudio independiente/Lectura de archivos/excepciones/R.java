import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class R{
    public static void main(String args[]){
        FileReader fr = null;
        FileWriter nl = null;
        try{
            File file = new File("file.txt");
            
                nl = new FileWriter(file,true);
                nl.write("Hola mundo desde el archivo");
                nl.write("\nEste es un ejemplo de lectura de archivos en Java");
                nl.write("\n1234567890");

                nl.close();
        
            fr = new FileReader(file);
            char [] a = new char[150];
            fr.read(a);
            for(char c: a)
            System.out.print(c);
        }catch(IOException e){
            e.printStackTrace();
        }finally{
            try{
                fr.close();
                }catch (IOException ex){
                    ex.printStackTrace();
                }

        }
    }
}
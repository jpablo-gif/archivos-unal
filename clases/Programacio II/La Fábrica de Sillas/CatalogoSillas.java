
import java.util.ArrayList;
import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;

public class CatalogoSillas{
    private String archivo;
    private ArrayList<Silla> sillas;
    public CatalogoSillas(String archivo){
        this.archivo=archivo;
        this.sillas= new ArrayList<>();
    }

    public void readingData(){
        File leer= new File(this.archivo);
        try {

            Scanner escaner = new Scanner(leer);
            while(escaner.hasNextLine()){
                String linea = escaner.nextLine();
                if(!linea.trim().isEmpty()){
                    procesarLinea(linea);
                }
            }
            escaner.close();
            
        } catch (FileNotFoundException e) {
            System.out.println("no se econtro :" + this.archivo);
        }
    }
    private void procesarLinea(String linea){


        Scanner escaner2 = new Scanner(linea);
        escaner2.useDelimiter(","); // supongo que usa como delimitador ",", osea que va saltando , por ,

        String referencia = escaner2.next().trim(); //lee cada token con el next y quita los espacios en blanco con trim
        String categoria = escaner2.next().trim();
        float precio = Float.parseFloat(escaner2.next().trim());
        float calificacion = Float.parseFloat(escaner2.next().trim());

        if (categoria.equalsIgnoreCase("presidencial")){
            String esImportada =escaner2.next().trim();

            Presidencial silla = new Presidencial(referencia, precio, calificacion, esImportada);

            sillas.add(silla);
        } else if (categoria.equalsIgnoreCase("gerencial")){

            Gerencial silla = new Gerencial(referencia, precio, calificacion);

            sillas.add(silla);
        }else if (categoria.equalsIgnoreCase("secretarial")){

            Secretarial silla = new Secretarial(referencia, precio, calificacion);

            sillas.add(silla);
        }else if (categoria.equalsIgnoreCase("tandem")){

            int puestos = Integer.parseInt(escaner2.next().trim());

            Tandem silla = new Tandem(referencia, precio, calificacion, puestos);

            sillas.add(silla);
        }else if (categoria.equalsIgnoreCase("ruedas")){
            String traccion = escaner2.next().trim();

            Ruedas silla = new Ruedas(referencia, precio, calificacion, traccion);

            sillas.add(silla);
        }else if (categoria.equalsIgnoreCase("masajeadora")){
            int modosUso = Integer.parseInt(escaner2.next().trim());
            boolean calefaccion= Boolean.parseBoolean(escaner2.next().trim());
            Masajeadora silla = new Masajeadora(referencia, precio, calificacion,modosUso,calefaccion);

            sillas.add(silla);
        }
        escaner2.close();
    }
    public ArrayList<Silla> getSillas(){
        return sillas;
    }
}
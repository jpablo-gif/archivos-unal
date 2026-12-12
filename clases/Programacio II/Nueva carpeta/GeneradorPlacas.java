import java.util.Random;

public class PlacaColombiana{
    private static final String LETRAS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final Random random = new Random();

    public static String generarPlaca(){
        StringBuilder placa = new StringBuilder();// para que es este StringBuilder

        //aqui generamos 3 letras aleatorias con un for

        for (inr i =0; i<3; i++){
            int index = random.nextInt(LETRAS.legth());//elige una letra  de toda la cadena escogida
            placa.append(LETRAS.charAt(index));// agrega un caracter de letras
        }
        placa.append("-");

        // generar 3 numeros aleatorias (0-9)´
        for (int i =0; i<3;i++){
            placa.append(random.nextInt(10));//explicame esto, esta sintaxis
        }
        return placa.toStrig();
    }
    public static void main(String[] args){
        for(int i =0; i<5; i++){
            System.out.println("Placa: "+ generarPlaca())
        }
    }
}
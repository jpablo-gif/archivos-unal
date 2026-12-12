import java.util.Random;

public class PlacaColombiana{
    private static final String LETRAS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final Random random = new Random();

    public static String generarPlaca(){
        StringBuilder placa = new StringBuilder();


        for (int i =0; i<3; i++){
            int index = random.nextInt(LETRAS.length());
            placa.append(LETRAS.charAt(index));
        }
        placa.append("-");

        for (int i =0; i<3;i++){
            placa.append(random.nextInt(10));//explicame esto, esta sintaxis
        }
        return placa.toString();
    }
    public static void main(String[] args){
        for(int i =0; i<100; i++){
            System.out.println("Placa: "+ generarPlaca());
        }
    }
}
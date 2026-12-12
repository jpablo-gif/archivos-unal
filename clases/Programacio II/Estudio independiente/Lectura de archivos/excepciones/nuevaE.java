
import java.util.Scanner;

public class nuevaE{
    public static void main(String[] args){
        int[] m = new int[10];
        for(int i =0; i<10;i++){
            m[i]=i;
        }
        try{
        Scanner sc = new Scanner(System.in);
        System.out.println("ingrese el item a ver");
        int ingresador =Integer.parseInt(sc.nextLine());
        System.out.println(m[ingresador]);
        }catch(Exception e){
            System.out.println("hubo un error");
        }finally{
            System.out.println("yo soy batman");
        }
        

    }
}
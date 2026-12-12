import java.util.Scanner;

public class CalculadorExcepciones{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        try{
            System.out.print("Ingresa el primer numero: ");
            int num1 = Integer.parseInt(scanner.nextLine());
            System.out.print("Ingresa el segundo numero: ");
            int num2 = Integer.parseInt(scanner.nextLine());
            System.out.print("operacion 1+,2-,3/");
            int op = Integer.parseInt(scanner.nextLine());

            switch(op){
                case 1:
                    System.out.println("Resultado: "+(num1+num2));
                    break;
                case 2:
                    System.out.println("Resultado: "+(num1-num2));
                    break;
                case 3:
                    System.out.println("Resultado: "+(num1/num2));
                    break;
                default:
                    System.out.println("no valida");
            }
        }catch (NumberFormatException e){
            System.out.println("ingreso texto, debe ser numeros");
        }catch (ArithmeticException e){
            System.out.println("11 mandamiento, jamas dividiras por cero");
        }catch (Exception e){
            System.out.println("algo paso"+e.getMessage());
        } finally{
            scanner.close();
        }
    }
}
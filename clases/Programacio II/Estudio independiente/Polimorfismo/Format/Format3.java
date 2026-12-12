public class Format3{
    public static void main(String args[]) {
        double n = 16685451.33312394;

        String s = String.format("%1$,10.5f", n);
        
        System.out.println(s);
        
    }
}
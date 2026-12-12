public class Main{
 public static void main(String[] args) {
     String sentence = "ya amanecio, amanecio, hay cielo azul amanecio, amanecio";
     int x = sentence.indexOf('i');
     int y = sentence.indexOf('a',3);
     int z = sentence.indexOf("amanecio");

     System.out.println("x: "+x+" y: "+y+" z: "+z);
 }
}
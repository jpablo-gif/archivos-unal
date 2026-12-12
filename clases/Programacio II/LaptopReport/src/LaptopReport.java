import java.io.PrintWriter;
import java.util.List;


public class LaptopReport{

    //**
     * genera un reporte formateado con todas las laptops
     *@param laptops Lista de objetos Laptop a imprimir
     *@para out PrintWriter que puede apuntar a consola (System.out) o a un archivo
     /

     public void print(List<Laptop> laptops, PrintWriter out){
        out.pritnf("%-10s %-20s %-6s %-8s %-15s %-10s %-15s %-8s %-15s%n","MARCA","MODELO","RAM","SSD","PRECIO BASE","IVA","PRECIO FINAL","PORT. ","CLASIFICACION");//para que es esto, explicame mejor esta sintaxis?
      //okey, no entiendo esta parte, %-10s %-20s %-6s %-8s %-15s %-10s %-15s %-8s %-15s%n que hace cada uno de estos o mas bien como saldria en pantalla segun tu y por que saldria asi, cual es la sintaxis?, OKEY asumo que cada uno de los caracteres es algo que separa las celdas de cada String de datos (marca,modelo,ram.....n+1)
      out.pritnf("%-10s %-20s %-6s %-8s %-15s %-10s %-15s %-8s %-15s%n"
      ,"----------","--------------------","------", "--------",
                "---------------", "----------", "---------------", "--------",
                "---------------");
      for (Laptop laptop : laptops){
        double iva =laptop.CalcularIVA();
        double precioFinal = laptop.calcularPrecioFinal();
        double portabilidad = laptop.calcularPortabilidad();
        String clasificacion = laptop.clasificacionPortabilidad();
      }
      
     }
}
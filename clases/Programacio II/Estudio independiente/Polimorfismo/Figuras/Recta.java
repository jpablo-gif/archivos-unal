import java.awt.Point;

public class Recta extends Figura1D{

    public Recta(int color, Point ptoIni, Point ptoFin){
        super(color, ptoIni, ptoFin);
    }

    @Override
    public void borra(){
        System.out.println("Borrando recta desde (" + getPtoIni().x + "," + getPtoIni().y + 
                          ") hasta (" + getPtoFin().x + "," + getPtoFin().y + ")");
    }
    
    @Override
    public void dibuja(){
        System.out.println("Dibujando recta desde (" + getPtoIni().x + "," + getPtoIni().y + 
                          ") hasta (" + getPtoFin().x + "," + getPtoFin().y + ")");
    }
}
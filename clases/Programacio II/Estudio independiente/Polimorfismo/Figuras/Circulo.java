import java.awt.Point;

public class Circulo extends Figura2D{
    private Point ptoCentro;
    private double radio;

    public Circulo(int color, int colorRelleno, Point ptoCentro, double radio ){
        super(color, colorRelleno);
        this.ptoCentro = ptoCentro;
        this.radio = radio;
    }
    
    @Override
    public void borra(){
        System.out.println("Borrando círculo con centro en (" + ptoCentro.x + "," + ptoCentro.y + 
                          ") y radio " + radio);
    }

    @Override
    public void dibuja(){
        System.out.println("Dibujando círculo con centro en (" + ptoCentro.x + "," + ptoCentro.y + 
                          ") y radio " + radio);
    }
}
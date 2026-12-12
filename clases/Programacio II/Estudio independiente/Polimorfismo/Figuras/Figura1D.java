
import java.awt.Point;

public abstract class Figura1D extends Figura{
    private Point ptoIni, ptoFin;

    public Figura1D(int color, Point ptoIni, Point ptoFin){
        super(color);
        this.ptoIni=ptoIni;
        this.ptoFin = ptoFin;
    }
    // En Figura1D añadir:
public Point getPtoIni() { return ptoIni; }
public Point getPtoFin() { return ptoFin; }
}
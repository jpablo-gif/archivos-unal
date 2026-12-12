public abstract class Figura2D extends Figura{

    private int colorRelleno;

    public Figura2D(int color, int colorRelleno){
        super(color);
        this.colorRelleno=colorRelleno;
    }

    public void cambiaRelleno(int color){
        colorRelleno=color;
    }
}
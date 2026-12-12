public abstract class Figura{

    private int color;
    public Figura(int color){
        this.color=color;
    }
    public void cambiaColor(int color){
        this.color=color;
    }
    public abstract void borra();

    public abstract void dibuja();

    public void mueveFigura(Figura f,Posicion pos){
        f.borra();
        f.dibuja(pos);
    }
}
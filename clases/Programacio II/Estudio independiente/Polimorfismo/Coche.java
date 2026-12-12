public class Coche extends Vehiculo{
    private int cilindrada;
    public Coche(Color color,int numSerie, int cilindrada){// metodo constructor obligatorio
        super(color,numSerie);//super tambien
        this.cilindrada=cilindrada;
    }

    public int cilindrada(){
        return cilindrada;
    }
    public void cambiarCilindrada(int c){
        this.cilindrada=c;
    }

    @Override

    public String toString(){
        return super.toString()+" , cilindrada= "+cilindrada;
    }
}
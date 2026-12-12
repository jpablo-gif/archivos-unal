public class Vehiculo{
    public static enum Color {ROJO,VERDE,AZUL};

    private Color color;
    private final int numSerie;

    public Vehiculo(Color color, int numSerie){
        this.color=color;
        this.numSerie=numSerie;
    }

    public Color color(){
        return color;
    }
    public int numSerie(){
        return numSerie;
    }
    public void pinta(Color c){
        color =c;
    }

    @Override
    public String toString(){
        return "Vehiculo -> numSerie= "+numSerie+" , color= "+color;
    }
}
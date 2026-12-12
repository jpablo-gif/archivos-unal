public class Tandem extends Silla{
    private int puestos;
    public Tandem(String referencia, float precio, float calificacion, int puestos){
        super(referencia, precio, calificacion);
        this.puestos=puestos;
    }
    @Override
    public String toString(){
        return super.toString()+ " numero de asientos: "+puestos;
    }
}
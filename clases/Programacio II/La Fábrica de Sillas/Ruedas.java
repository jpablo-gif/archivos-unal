public class Ruedas extends Silla{
    private String traccion;
    public Ruedas(String referencia,float precio,float calificacion,String traccion){
        super(referencia,precio,calificacion);
        this.traccion=traccion;
    }
    @Override
    public String toString(){
    return super.toString()+ " Traccion: "+traccion;
    }
}
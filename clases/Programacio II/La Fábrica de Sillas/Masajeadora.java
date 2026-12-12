public class Masajeadora extends Silla{
    private int modosUso;
    private boolean calefaccion;
    public Masajeadora(String referencia,float precio,float calificacion,int modosUso,boolean calefaccion){
        super(referencia,precio,calificacion);
        this.modosUso=modosUso;
        this.calefaccion=calefaccion;
    }
    @Override
        public String toString(){
        return super.toString()+ " modos de uso: "+modosUso+ (calefaccion?" Sí ":" No ");
    }

}
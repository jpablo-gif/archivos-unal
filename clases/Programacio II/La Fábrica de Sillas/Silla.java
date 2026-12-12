public abstract class  Silla{
    protected String referencia;
    protected float precio;
    protected float calificacion;
    protected  Silla(String referencia,float precio, float calificacion){
        this.calificacion=calificacion;
        this.precio=precio;
        this.referencia=referencia;
    }
    public String toString(){
        return "Referencia: "+referencia+" precio: "+precio+" calificacion: "+calificacion;
    }
}
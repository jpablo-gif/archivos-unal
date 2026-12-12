public class Gerencial extends Silla implements Removible{
    public Gerencial(String referencia, float precio, float calificacion){
        super(referencia, precio, calificacion);
    }

    @Override
    public boolean removerDelCatalogo(){
        if(calificacion<4 || precio>300000){
            return true;
        }
        return false;
    }
    @Override
    public String toString(){
        return super.toString();
    }
    
}
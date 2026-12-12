public class Secretarial extends Silla implements Removible{
    public Secretarial(String referencia, float precio, float calificacion){
        super(referencia, precio, calificacion);
    }
    @Override
    public boolean removerDelCatalogo(){
        if(calificacion<3 || precio> 200000){
            return true;
        }
        return false;
    }
    @Override
    public String toString(){
        return super.toString();
    }
}
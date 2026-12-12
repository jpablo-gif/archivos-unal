public class Presidencial extends Silla implements Removible{
    private String esImportada;

    public Presidencial (String referencia, float precio, float calificacion, String esImportada){
        super(referencia, precio, calificacion);
        this.esImportada=esImportada;
    }
    @Override
    public boolean removerDelCatalogo(){
        if ((esImportada.equalsIgnoreCase("si") && calificacion < 3.5) || precio >400000 ){
            return true;
        }
        return false;
    }
        @Override
    public String toString(){
        return super.toString()+ " Importada?: "+esImportada;
    }
}
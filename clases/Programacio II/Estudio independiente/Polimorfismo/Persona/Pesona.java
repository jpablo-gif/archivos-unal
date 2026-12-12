public class Pesona{
    private String nombre;
    private String dni;

    public Pesona(String nombre, String dni){
        this.nombre=nombre;
        this.dni=dni;
    }

    public String dni(){
        return dni;
    }
     
    @Override
    public String toString(){
        return "(dni= "+dni+", nombre= "+ nombre+ ")";
    }

    @Override
    public boolean equals(Object obj){
        if(!(obj instanceof Pesona)){
            return false;
        }
        return dni.equals(((Pesona) obj).dni);
    }
}
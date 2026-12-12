import java.util.ArrayList;


public class GrupoPersonas{

    private ArrayList<Pesona> personas = new ArrayList<Pesona>();

    public boolean anhadePersona(Pesona p){
        if(personas.contains(p)){
            return false;
        }

        personas.add(p);
        return true;
    }
    public boolean eliminaPersona(Pesona p){
        return personas.remove(p);
    }

    public boolean elimaPersona(String dni){
        for (int i=0; i<personas.size();i++){
            if(personas.get(i).dni().equals(dni)){
                personas.remove(i);
                return true;
            }
        }
        return false;
    }

    public String toString(){
        return personas.toString();
    }
}
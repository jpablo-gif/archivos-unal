public class Main {
    public static void main(String[] args) {
        // Crear un grupo de personas
        GrupoPersonas grupo = new GrupoPersonas();
        
        // Crear algunas personas
        Pesona p1 = new Pesona("Ana García", "12345678A");
        Pesona p2 = new Pesona("Juan Pérez", "87654321B");
        Pesona p3 = new Pesona("María López", "11111111C");
        Pesona p4 = new Pesona("Carlos Ruiz", "22222222D");
        
        // Añadir personas al grupo
        System.out.println("=== AÑADIENDO PERSONAS ===");
        System.out.println("Añadir p1: " + grupo.anhadePersona(p1)); // true
        System.out.println("Añadir p2: " + grupo.anhadePersona(p2)); // true
        System.out.println("Añadir p3: " + grupo.anhadePersona(p3)); // true
        
        System.out.println("\nGrupo actual:");
        System.out.println(grupo);
        
        // Intentar añadir una persona repetida (mismo DNI)
        System.out.println("\n=== INTENTANDO AÑADIR PERSONA REPETIDA ===");
        Pesona p1_repetida = new Pesona("Ana Gómez", "12345678A"); // Mismo DNI
        System.out.println("Añadir p1_repetida: " + grupo.anhadePersona(p1_repetida)); // false
        
        System.out.println("\nGrupo después de intentar repetido:");
        System.out.println(grupo);
        
        // Añadir p4
        System.out.println("\nAñadir p4: " + grupo.anhadePersona(p4)); // true
        System.out.println("\nGrupo actual:");
        System.out.println(grupo);
        
        // Eliminar persona por objeto
        System.out.println("\n=== ELIMINANDO POR OBJETO ===");
        System.out.println("Eliminar p2: " + grupo.eliminaPersona(p2)); // true
        System.out.println("Eliminar p2 de nuevo: " + grupo.eliminaPersona(p2)); // false
        
        System.out.println("\nGrupo después de eliminar p2:");
        System.out.println(grupo);
        
        // Eliminar persona por DNI
        System.out.println("\n=== ELIMINANDO POR DNI ===");
        System.out.println("Eliminar DNI 11111111C: " + grupo.elimaPersona("11111111C")); // true
        System.out.println("Eliminar DNI 99999999Z (inexistente): " + grupo.elimaPersona("99999999Z")); // false
        
        System.out.println("\nGrupo final:");
        System.out.println(grupo);
        
        // Probar con un grupo vacío
        System.out.println("\n=== PROBANDO CON GRUPO VACÍO ===");
        GrupoPersonas grupoVacio = new GrupoPersonas();
        System.out.println("Grupo vacío: " + grupoVacio);
        System.out.println("Eliminar persona de grupo vacío: " + grupoVacio.eliminaPersona(p1)); // false
        System.out.println("Eliminar por DNI de grupo vacío: " + grupoVacio.elimaPersona("12345678A")); // false
        
        // Probar el método equals de Persona
        System.out.println("\n=== PROBANDO EQUALS DE PERSONA ===");
        Pesona p5 = new Pesona("Ana Torres", "12345678A");
        System.out.println("p1.equals(p5): " + p1.equals(p5)); // true (mismo DNI)
        System.out.println("p1.equals(p2): " + p1.equals(p2)); // false (diferente DNI)
        System.out.println("p1.equals(null): " + p1.equals(null)); // false
        System.out.println("p1.equals(\"Hola\"): " + p1.equals("Hola")); // false
    }
}
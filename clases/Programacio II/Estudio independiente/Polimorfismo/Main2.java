public class Main2{
    public static void main(String[] args) {
        Vehiculo v = new Vehiculo(Vehiculo.Color.VERDE, 1086134346);
        Coche c = new Coche(Vehiculo.Color.ROJO, 1086134344, 125);
        Barco b = new Barco(Vehiculo.Color.AZUL, 1086134343);

        System.err.println(v.numSerie());
        c.pinta(Vehiculo.Color.VERDE);
        System.err.println(c.color());
        

    }
}
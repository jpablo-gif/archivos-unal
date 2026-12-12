class Format2{
    public static void main (String args[]){
        double d = 9876.54321;
        String s= String.format("valor formateado: %.3f",d);

        System.err.println(s);
    }
}
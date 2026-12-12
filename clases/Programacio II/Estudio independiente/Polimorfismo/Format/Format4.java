class Format4{
    public static void main(String args[]){

        double d = 1500.75;

        String s = "kilometers";

        String res = String.format("%2$s %1$,7.1f ", d,s);

        System.err.println(res);
        
    }
}
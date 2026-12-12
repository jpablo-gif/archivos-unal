class Format1{
    public static void main(String args[]){
        String s= "GeeksForGeeks";

        String res= String.format("welcome to %.0s!",s);
        System.err.println(res);
    }
}
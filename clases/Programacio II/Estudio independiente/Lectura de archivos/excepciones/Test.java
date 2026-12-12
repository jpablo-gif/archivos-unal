
public class Test{

    public void dividir(int a, int b) throws Exception{
        if(b==0){
            throw new Exception("11 mandamiento");
        }
        System.out.println("Resultado: "+ (a/b));
    }
    public static void main(String[] args){
        Test t= new Test();

        try{
            t.dividir(10,0);
        }catch (Exception e){
            System.out.println("error: "+e.getMessage());
        }

        try{
            t.dividir(10,2);
        }catch (Exception e){
            System.out.println("error"+ e.getMessage());
        }
    }
}
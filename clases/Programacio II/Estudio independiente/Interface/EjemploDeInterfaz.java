
interface TestInterface {

    final int a = 10; //valor final

    void display();// metodo abstracto
}

class testClass implements TestInterface{

    public void display(){
        System.out.println("Anything");
    }
}

class EjemploDeInterfaz{
    public static void main(String[] args){
        testClass t = new testClass();
        t.display();//Anithyng
        System.out.println(t.a);//10
    }
}
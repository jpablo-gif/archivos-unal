interface TestInterfance{
    final int a = 10;

    default void display(){
        System.out.println("hello");//predefinimos metodo
    }
}

class TestClass implements TestInterfance{
    public static void main(String[] args){
        TestClass t = new TestClass();
        t.display();
    }
}
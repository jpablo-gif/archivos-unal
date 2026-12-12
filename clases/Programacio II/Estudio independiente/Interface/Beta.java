interface A{
    void method1();
    void method2();
}

interface B extends A{
    void method3();
}

class Beta implements B{
    public void method1(){
        System.out.println("method 1");
    }

    public void method2(){
        System.out.println("method 2");
    }

    public void method3(){
        System.out.println("method 3");
    }

    public static void main(String[] args){

        Beta b = new Beta();

        b.method1();
        b.method2();
        b.method3();
    }
}
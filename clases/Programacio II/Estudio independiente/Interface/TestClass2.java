interface TestInterface2 {
    final int a = 10;
    
    default void display() {   // ← default
        System.out.println("hello");
    }
}

class TestClass2 implements TestInterface2 {
    public static void main(String[] args) {
        TestClass2 obj = new TestClass2();
        obj.display();  // ✅ Llamada con objeto
    }
}
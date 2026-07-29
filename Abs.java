abstract class A {
    abstract void show();
}

class B extends A {
    void show() {
        System.out.println("Abstract Method Called");
    }
}

public class Abs {
    public static void main(String[] args) {
        B obj = new B();
        obj.show();
    }
}
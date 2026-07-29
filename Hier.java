class A {
    void show() {
        System.out.println("This is Parent Class");
    }
}

class B extends A {
    void display() {
        System.out.println("This is Child Class B");
    }
}

class C extends A {
    void print() {
        System.out.println("This is Child Class C");
    }
}

public class Hier {
    public static void main(String[] args) {
        B obj1 = new B();
        C obj2 = new C();

        obj1.show();
        obj1.display();

        obj2.show();
        obj2.print();
    }
}
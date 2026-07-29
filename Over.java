class Over {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        Over obj = new Over();

        System.out.println("Sum of 2 numbers = " + obj.add(10, 20));
        System.out.println("Sum of 3 numbers = " + obj.add(10, 20, 30));
    }
}
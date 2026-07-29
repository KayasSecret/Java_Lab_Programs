class Para {
    int id;
    String name;

    Para(int i, String n) {
        id = i;
        name = n;
    }

    void show() {
        System.out.println("Id = " + id);
        System.out.println("Name = " + name);
    }

    public static void main(String[] args) {
        Para s1 = new Para(101, "Rahul");

        s1.show();
    }
}
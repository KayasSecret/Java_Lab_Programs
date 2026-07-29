import java.util.Scanner;

public class Stu {

    String name;
    int roll;
    int m1, m2, m3, m4, m5;
    double avg;

    void input() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter Name: ");
            name = sc.nextLine();

            System.out.print("Enter Roll No: ");
            roll = sc.nextInt();

            System.out.print("Enter Marks of Subject 1: ");
            m1 = sc.nextInt();

            System.out.print("Enter Marks of Subject 2: ");
            m2 = sc.nextInt();

            System.out.print("Enter Marks of Subject 3: ");
            m3 = sc.nextInt();

            System.out.print("Enter Marks of Subject 4: ");
            m4 = sc.nextInt();

            System.out.print("Enter Marks of Subject 5: ");
            m5 = sc.nextInt();
        }
    }

    void stream() {
        avg = (m1 + m2 + m3 + m4 + m5) / 5.0;

        System.out.println("\nName : " + name);
        System.out.println("Roll No : " + roll);
        System.out.println("Average : " + avg);

        if (avg >= 90)
            System.out.println("Stream : Computer");
        else if (avg >= 80)
            System.out.println("Stream : Electronics");
        else if (avg >= 75)
            System.out.println("Stream : Mechanical");
        else if (avg >= 70)
            System.out.println("Stream : Chemical");
        else if (avg >= 60)
            System.out.println("Stream : Civil");
        else
            System.out.println("No Stream Assigned");
    }

    public static void main(String[] args) {
        Stu s = new Stu();

        s.input();
        s.stream();
    }
}
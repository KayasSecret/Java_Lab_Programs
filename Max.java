import java.util.Scanner;

public class Max {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] a = new int[100];

        System.out.println("Enter 100 numbers:");

        for (int i = 0; i < 100; i++) {
            a[i] = sc.nextInt();
        }

        int max = a[0];

        for (int i = 1; i < 100; i++) {
            if (a[i] > max) {
                max = a[i];
            }
        }

        System.out.println("Maximum number is: " + max);

        sc.close();
    }
}
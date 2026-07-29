import java.util.Scanner;
public class Loop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n, i;

        System.out.print("Enter a number: ");
        n = sc.nextInt();

        System.out.println("Using for loop");
        for (i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }

        System.out.println();

        System.out.println("Using while loop");
        i = 1;
        while (i <= n) {
            System.out.print(i + " ");
            i++;
        }

        System.out.println();

        System.out.println("Using do while loop");
        i = 1;
        do {
            System.out.print(i + " ");
            i++;
        } while (i <= n);

        sc.close();
    }
}
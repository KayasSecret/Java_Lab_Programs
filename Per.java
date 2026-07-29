import java.util.Scanner;

public class Per {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n, sum;

        System.out.print("Enter the limit: ");
        n = sc.nextInt();

        System.out.println("Perfect numbers are:");

        for (int i = 1; i <= n; i++) {
            sum = 0;

            for (int j = 1; j < i; j++) {
                if (i % j == 0) {
                    sum = sum + j;
                }
            }

            if (sum == i) {
                System.out.print(i + " ");
            }
        }

        sc.close();
    }
}
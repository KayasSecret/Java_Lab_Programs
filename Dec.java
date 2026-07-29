import java.util.Scanner;

public class Dec {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Enter a decimal number: ");
        n = sc.nextInt();

        String binary = Integer.toBinaryString(n);

        System.out.println("Binary number = " + binary);

        sc.close();
    }
}
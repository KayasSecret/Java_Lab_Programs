import java.util.Scanner;

public class Alpha {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char ch;

        System.out.print("Enter a character: ");
        ch = sc.next().charAt(0);

        if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
            System.out.println("It is an alphabet.");
        } else {
            System.out.println("It is not an alphabet.");
        }

        sc.close();
    }
}
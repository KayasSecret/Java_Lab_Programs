import java.util.Scanner;

public class Str {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s;
        int upper = 0, lower = 0;

        System.out.print("Enter a string: ");
        s = sc.nextLine();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                upper++;
            } else if (ch >= 'a' && ch <= 'z') {
                lower++;
            }
        }

        System.out.println("Capital Letters = " + upper);
        System.out.println("Small Letters = " + lower);

        sc.close();
    }
}
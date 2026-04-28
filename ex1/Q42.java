import java.util.Scanner;
public class Q42 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine().toLowerCase().trim();
        String rev = new StringBuilder(s).reverse().toString();
        if (s.equals(rev))
            System.out.println("\"" + s + "\" is a palindrome.");
        else
            System.out.println("\"" + s + "\" is NOT a palindrome.");
        sc.close();
    }
}

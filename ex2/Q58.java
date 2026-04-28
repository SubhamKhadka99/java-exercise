import java.util.Scanner;
public class Q58 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter password: ");
        String pwd = sc.nextLine();
        if (!pwd.isEmpty() && pwd.length() >= 8) System.out.println("Valid password.");
        else                                      System.out.println("Invalid password.");
        sc.close();
    }
}

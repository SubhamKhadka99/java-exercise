import java.util.Scanner;
public class Q37 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter password: ");
        String pwd = sc.nextLine();
        if (pwd.length() >= 8) System.out.println("Valid password length.");
        else                   System.out.println("Password too short (min 8 chars).");
        sc.close();
    }
}

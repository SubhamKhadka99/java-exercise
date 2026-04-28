import java.util.Scanner;
public class Q49 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String correctUser = "admin";
        String correctPass = "password123";
        System.out.print("Username: ");
        String user = sc.next();
        System.out.print("Password: ");
        String pass = sc.next();
        if (user.equals(correctUser) && pass.equals(correctPass))
            System.out.println("Login successful.");
        else
            System.out.println("Invalid credentials.");
        sc.close();
    }
}

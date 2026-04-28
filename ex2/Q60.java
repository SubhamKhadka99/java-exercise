import java.util.Scanner;
public class Q60 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Admin? (true/false): ");     boolean admin  = sc.nextBoolean();
        System.out.print("Active? (true/false): ");    boolean active = sc.nextBoolean();
        System.out.print("User? (true/false): ");      boolean user   = sc.nextBoolean();
        System.out.print("Banned? (true/false): ");    boolean banned = sc.nextBoolean();
        if ((admin && active) || (user && !banned)) System.out.println("Access granted.");
        else                                         System.out.println("Access denied.");
        sc.close();
    }
}

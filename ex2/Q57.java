import java.util.Scanner;
public class Q57 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter day (1=Mon...7=Sun): ");
        int day = sc.nextInt();
        if (day == 6 || day == 7) System.out.println("It's a weekend!");
        else                      System.out.println("It's a weekday.");
        sc.close();
    }
}

import java.util.Scanner;
public class Q32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if (n >= 50 && n <= 100) System.out.println(n + " is within range 50-100.");
        else                     System.out.println(n + " is outside range 50-100.");
        sc.close();
    }
}

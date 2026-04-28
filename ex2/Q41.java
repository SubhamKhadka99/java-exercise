import java.util.Scanner;
public class Q41 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if (n >= 10 && n <= 50) System.out.println(n + " is between 10 and 50.");
        else                    System.out.println(n + " is NOT between 10 and 50.");
        sc.close();
    }
}

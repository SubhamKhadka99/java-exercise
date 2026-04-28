import java.util.Scanner;
public class Q55 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if (n > 0 && n % 2 != 0) System.out.println(n + " is positive and odd.");
        else                      System.out.println(n + " does NOT meet conditions.");
        sc.close();
    }
}

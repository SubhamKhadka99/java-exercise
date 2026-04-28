import java.util.Scanner;
public class Q31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if (n >= 1 && n <= 100) System.out.println(n + " is between 1 and 100.");
        else                    System.out.println(n + " is NOT between 1 and 100.");
        sc.close();
    }
}

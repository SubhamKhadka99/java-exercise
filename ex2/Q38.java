import java.util.Scanner;
public class Q38 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter lower bound: ");
        int low = sc.nextInt();
        System.out.print("Enter upper bound: ");
        int high = sc.nextInt();
        System.out.print("Enter number:      ");
        int n = sc.nextInt();
        if (n < low || n > high) System.out.println(n + " is OUTSIDE the range.");
        else                     System.out.println(n + " is inside the range.");
        sc.close();
    }
}

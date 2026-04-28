import java.util.Scanner;
public class Q46 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if (n % 2 == 0 && n > 100) System.out.println(n + " is even AND greater than 100.");
        else                        System.out.println(n + " does NOT meet both conditions.");
        sc.close();
    }
}

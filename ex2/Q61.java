import java.util.Scanner;
public class Q61 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        // NOT (n>=10 AND n<=100) means outside that range
        if (!(n >= 10 && n <= 100)) System.out.println(n + " is outside [10, 100].");
        else                        System.out.println(n + " is inside [10, 100].");
        sc.close();
    }
}

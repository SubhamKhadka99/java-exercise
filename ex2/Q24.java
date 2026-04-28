import java.util.Scanner;
public class Q24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.print("Enter divisor:  ");
        int d = sc.nextInt();
        num %= d;
        System.out.println("After %=: " + num);
        sc.close();
    }
}

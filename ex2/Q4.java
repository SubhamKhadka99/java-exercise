import java.util.Scanner;
public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter dividend: ");
        double a = sc.nextDouble();
        System.out.print("Enter divisor: ");
        double b = sc.nextDouble();
        if (b == 0) System.out.println("Error: Division by zero.");
        else System.out.println("Quotient: " + (a / b));
        sc.close();
    }
}

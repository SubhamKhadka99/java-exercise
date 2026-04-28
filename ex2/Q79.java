import java.util.Scanner;
public class Q79 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Purchase amount: ");
        double amount = sc.nextDouble();
        System.out.println((amount >= 1000) ? "Discount Applied" : "No Discount");
        sc.close();
    }
}

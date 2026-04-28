import java.util.Scanner;
public class Q78 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.println((n % 5 == 0) ? "Divisible" : "Not Divisible");
        sc.close();
    }
}

import java.util.Scanner;
public class Q14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        double num = sc.nextDouble();
        System.out.println("Square root of " + num + " = " + Math.sqrt(num));
        sc.close();
    }
}

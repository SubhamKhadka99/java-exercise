import java.util.Scanner;
public class Q52 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter temperature: ");
        double temp = sc.nextDouble();
        if (temp < 0 || temp > 40) System.out.println("Extreme temperature!");
        else                       System.out.println("Temperature is normal.");
        sc.close();
    }
}

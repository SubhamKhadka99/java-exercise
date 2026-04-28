import java.util.Scanner;
public class Q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Temperature value: ");
        double temp = sc.nextDouble();
        System.out.print("Convert to (F/C): ");
        String conv = sc.next().toUpperCase();
        if (conv.equals("F")) {
            double fahrenheit = (9.0 / 5.0 * temp) + 32;
            System.out.printf("%.2f°C = %.2f°F%n", temp, fahrenheit);
        } else if (conv.equals("C")) {
            double celsius = (temp - 32) * 5.0 / 9.0;
            System.out.printf("%.2f°F = %.2f°C%n", temp, celsius);
        } else {
            System.out.println("Invalid input. Use F or C.");
        }
        sc.close();
    }
}

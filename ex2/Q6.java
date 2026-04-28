import java.util.Scanner;
public class Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        double a = sc.nextDouble(), b = sc.nextDouble(), c = sc.nextDouble();
        // Use 3.0 to force decimal division
        double avg = (a + b + c) / 3.0;
        System.out.println("Average: " + avg);
        sc.close();
    }
}

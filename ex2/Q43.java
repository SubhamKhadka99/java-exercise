import java.util.Scanner;
public class Q43 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age:    ");
        int age = sc.nextInt();
        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();
        if (age >= 18 && salary >= 20000) System.out.println("Eligible.");
        else                              System.out.println("NOT eligible.");
        sc.close();
    }
}

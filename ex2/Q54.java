import java.util.Scanner;
public class Q54 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Age: ");
        int age = sc.nextInt();
        System.out.print("Student? (true/false): ");
        boolean student = sc.nextBoolean();
        if (age > 60 || student) System.out.println("Gets a discount.");
        else                     System.out.println("No discount.");
        sc.close();
    }
}

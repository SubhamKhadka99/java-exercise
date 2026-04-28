import java.util.Scanner;
public class Q45 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Math marks:    ");
        int math = sc.nextInt();
        System.out.print("Science marks: ");
        int sci = sc.nextInt();
        if (math >= 40 && sci >= 40) System.out.println("Passed both subjects.");
        else                         System.out.println("Failed.");
        sc.close();
    }
}

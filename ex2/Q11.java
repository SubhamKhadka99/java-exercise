import java.util.Scanner;
public class Q11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Principal: ");
        int principal = sc.nextInt();
        System.out.print("Rate (%):  ");
        float rate = sc.nextFloat();
        System.out.print("Time (yr): ");
        int time = sc.nextInt();
        double si = (principal * rate * time) / 100.0;
        System.out.println("Simple Interest: " + si);
        sc.close();
    }
}

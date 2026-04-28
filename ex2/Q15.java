import java.util.Scanner;
public class Q15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int temp = num, digits = 0;
        while (temp != 0) { temp /= 10; digits++; }
        temp = num;
        int sum = 0;
        while (temp != 0) {
            int d = temp % 10;
            sum += (int) Math.pow(d, digits);
            temp /= 10;
        }
        if (sum == num) System.out.println(num + " is an Armstrong number.");
        else            System.out.println(num + " is NOT an Armstrong number.");
        sc.close();
    }
}

import java.util.Scanner;
public class Q33 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        int greatest = a;
        if (b > greatest) greatest = b;
        if (c > greatest) greatest = c;
        System.out.println("Greatest: " + greatest);
        sc.close();
    }
}

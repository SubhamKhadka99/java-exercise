import java.util.Scanner;
public class Q40 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        int second;
        if ((a >= b && a <= c) || (a >= c && a <= b)) second = a;
        else if ((b >= a && b <= c) || (b >= c && b <= a)) second = b;
        else second = c;
        System.out.println("Second largest: " + second);
        sc.close();
    }
}

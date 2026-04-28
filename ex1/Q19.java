import java.util.Scanner;
public class Q19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to cube: ");
        double n = sc.nextDouble();
        double cube = Math.pow(n, 3);
        System.out.println("Cube of " + n + " = " + cube);
        sc.close();
    }
}

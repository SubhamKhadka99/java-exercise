import java.util.Scanner;
public class Q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length: ");
        double l = sc.nextDouble();
        System.out.print("Enter width:  ");
        double w = sc.nextDouble();
        System.out.println("Area:      " + (l * w));
        System.out.println("Perimeter: " + (2 * (l + w)));
        sc.close();
    }
}

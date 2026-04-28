import java.util.Scanner;
public class Q12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an int: ");
        int    n = sc.nextInt();
        System.out.print("Enter a float: ");
        float  f = sc.nextFloat();
        System.out.print("Enter a char: ");
        char   c = sc.next().charAt(0);
        sc.nextLine(); // consume leftover newline
        System.out.print("Enter a String: ");
        String s = sc.nextLine();

        System.out.println("int:    " + n);
        System.out.println("float:  " + f);
        System.out.println("char:   " + c);
        System.out.println("String: " + s);
        sc.close();
    }
}

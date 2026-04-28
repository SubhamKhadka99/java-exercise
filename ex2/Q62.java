import java.util.Scanner;
public class Q62 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter input: ");
        String input = sc.nextLine();
        if (input != null && !input.isEmpty()) System.out.println("Valid input.");
        else                                   System.out.println("Invalid: null or empty.");
        sc.close();
    }
}

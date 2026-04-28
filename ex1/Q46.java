import java.util.Scanner;
public class Q46 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        // replaceAll with regex removes all vowels (upper and lower case)
        String result = s.replaceAll("[aeiouAEIOU]", "");
        System.out.println("After removing vowels: " + result);
        sc.close();
    }
}

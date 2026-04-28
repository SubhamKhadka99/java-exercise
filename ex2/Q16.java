import java.util.Scanner;
public class Q16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        String s = Integer.toString(num);
        System.out.print("Digits: ");
        for (char c : s.toCharArray()) System.out.print(c + " ");
        System.out.println();
        sc.close();
    }
}

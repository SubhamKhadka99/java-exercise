import java.util.Scanner;
public class Q53 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char c = sc.next().toLowerCase().charAt(0);
        boolean isVowel = (c=='a'||c=='e'||c=='i'||c=='o'||c=='u');
        if (!isVowel) System.out.println(c + " is a consonant.");
        else          System.out.println(c + " is a vowel.");
        sc.close();
    }
}

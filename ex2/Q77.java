import java.util.Scanner;
public class Q77 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char c = sc.next().toLowerCase().charAt(0);
        boolean isVowel = (c=='a'||c=='e'||c=='i'||c=='o'||c=='u');
        String result = isVowel ? "Vowel" : "Consonant";
        System.out.println(c + " is a " + result);
        sc.close();
    }
}

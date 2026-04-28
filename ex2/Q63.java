import java.util.Scanner;
public class Q63 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Score: ");    int score = sc.nextInt();
        System.out.print("Level: ");    int level = sc.nextInt();
        System.out.print("Bonus? (true/false): "); boolean bonus = sc.nextBoolean();
        if (score >= 100 && (level >= 5 || bonus)) System.out.println("Player wins!");
        else                                        System.out.println("Keep playing.");
        sc.close();
    }
}

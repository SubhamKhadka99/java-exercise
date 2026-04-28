import java.util.Scanner;
public class Q51 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Attendance % : ");
        double att = sc.nextDouble();
        System.out.print("Injured? (true/false): ");
        boolean injured = sc.nextBoolean();
        if (att >= 75 && !injured) System.out.println("Qualifies for sports.");
        else                       System.out.println("Does NOT qualify.");
        sc.close();
    }
}

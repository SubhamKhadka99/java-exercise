import java.util.Scanner;
public class Q59 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Marks: ");      int marks = sc.nextInt();
        System.out.print("Attendance %: "); int att = sc.nextInt();
        System.out.print("Special permission? (true/false): ");
        boolean special = sc.nextBoolean();
        if ((marks >= 75 && att >= 80) || special) System.out.println("Distinction!");
        else                                        System.out.println("No distinction.");
        sc.close();
    }
}

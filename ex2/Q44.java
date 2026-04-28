import java.util.Scanner;
public class Q44 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int subjects = 3;
        int[] marks = new int[subjects];
        int total = 0;
        System.out.println("Enter marks for 3 subjects:");
        for (int i = 0; i < subjects; i++) {
            System.out.print("Subject " + (i+1) + ": ");
            marks[i] = sc.nextInt();
            total += marks[i];
        }
        double average = (double) total / subjects;
        boolean valid = true;
        for (int m : marks) if (m < 40) { valid = false; break; }
        if (valid && total >= average) System.out.println("Passed all subjects.");
        else                          System.out.println("Did not meet requirements.");
        sc.close();
    }
}

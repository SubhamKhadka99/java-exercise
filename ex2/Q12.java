import java.util.Scanner;
public class Q12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int subjects = 5;
        int maxMarks = 100;
        int[] marks = new int[subjects];
        System.out.println("Enter marks for 5 subjects:");
        int total = 0;
        for (int i = 0; i < subjects; i++) {
            System.out.print("Subject " + (i+1) + ": ");
            marks[i] = sc.nextInt();
            total += marks[i];
        }
        double percentage = (double) total / (subjects * maxMarks) * 100;
        System.out.println("Total Marks: " + total);
        System.out.printf("Percentage:  %.2f%%%n", percentage);
        sc.close();
    }
}

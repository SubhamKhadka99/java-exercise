import java.util.Scanner;
public class Q19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks (out of 100) for:");
        System.out.print("Attendance (weight 20%):    "); double att = sc.nextDouble();
        System.out.print("Assignment-1 (weight 20%):  "); double a1  = sc.nextDouble();
        System.out.print("Assignment-2 (weight 20%):  "); double a2  = sc.nextDouble();
        System.out.print("Mid-Term Exam (weight 40%): "); double mid = sc.nextDouble();
        double score = (att*0.20) + (a1*0.20) + (a2*0.20) + (mid*0.40);
        System.out.printf("Final Weighted Score: %.2f%n", score);
        sc.close();
    }
}

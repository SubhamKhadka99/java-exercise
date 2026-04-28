import java.util.Scanner;
public class Q76 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks: ");
        int marks = sc.nextInt();
        String grade = (marks >= 50) ? "Pass" : "Fail";
        System.out.println("Result: " + grade);
        sc.close();
    }
}

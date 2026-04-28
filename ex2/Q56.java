import java.util.Scanner;
public class Q56 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Salary: ");
        int salary = sc.nextInt();
        System.out.print("Credit score: ");
        int credit = sc.nextInt();
        if (salary >= 30000 && credit >= 700) System.out.println("Loan approved.");
        else                                   System.out.println("Loan NOT approved.");
        sc.close();
    }
}

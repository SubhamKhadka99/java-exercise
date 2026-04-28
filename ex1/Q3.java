public class Q3 {
    public static void main(String[] args) {
        // "Sum: " + 5 + 5  → left-to-right string concat → "Sum: 55"
        System.out.println("Sum: " + 5 + 5);
        // "Sum: " + (5+5)  → evaluates (5+5)=10 first → "Sum: 10"
        System.out.println("Sum: " + (5 + 5));
    }
}

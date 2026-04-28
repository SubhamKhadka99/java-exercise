public class Q10 {
    public static void main(String[] args) {
        // Implicit (widening): int → double automatically
        int i = 7;
        double d = i;
        System.out.println("Implicit cast (int→double): " + d);

        // Explicit (narrowing): double → int, decimal part is truncated
        double pi = 9.99;
        int truncated = (int) pi;
        System.out.println("Explicit cast (double→int): " + truncated);
    }
}

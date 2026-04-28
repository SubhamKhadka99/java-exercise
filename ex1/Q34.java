public class Q34 {
    public static void main(String[] args) {
        String a = "Java";
        String b = "Java";
        String c = "java";
        // Always use .equals() for string comparison, never ==
        System.out.println("a.equals(b): " + a.equals(b));   // true
        System.out.println("a.equals(c): " + a.equals(c));   // false (case-sensitive)
    }
}

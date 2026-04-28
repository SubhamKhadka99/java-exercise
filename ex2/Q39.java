public class Q39 {
    public static void main(String[] args) {
        String a = new String("hello");
        String b = new String("hello");
        // == compares references (memory addresses) → false for different objects
        System.out.println("== comparison:     " + (a == b));
        // .equals() compares content → true
        System.out.println(".equals() comparison: " + a.equals(b));
    }
}

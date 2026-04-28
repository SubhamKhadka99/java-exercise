public class Q44 {
    public static void main(String[] args) {
        String a = "hello";
        String b = "HELLO";
        System.out.println("equals():           " + a.equals(b));           // false
        System.out.println("equalsIgnoreCase(): " + a.equalsIgnoreCase(b)); // true
    }
}

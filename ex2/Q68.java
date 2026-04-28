public class Q68 {
    public static void main(String[] args) {
        int a = 5;
        // a++  → uses a(5), then a becomes 6
        // ++a  → a becomes 7, uses 7
        // result = 5 + 7 = 12
        int result = a++ + ++a;
        System.out.println("a++ + ++a = " + result + "  (a is now " + a + ")");
    }
}

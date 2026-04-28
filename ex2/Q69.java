public class Q69 {
    public static void main(String[] args) {
        int x = 10;
        // --x  → x becomes 9, uses 9
        // x--  → uses x(9), then x becomes 8
        // result = 9 + 9 = 18
        int result = --x + x--;
        System.out.println("--x + x-- = " + result + "  (x is now " + x + ")");
    }
}

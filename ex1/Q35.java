public class Q35 {
    public static void main(String[] args) {
        String s = "Hello, World!";
        // substring(start) → from index to end
        System.out.println("From index 7: " + s.substring(7));
        // substring(start, end) → end index is exclusive
        System.out.println("Index 0 to 5: " + s.substring(0, 5));
    }
}

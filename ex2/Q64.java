public class Q64 {
    public static void main(String[] args) {
        int x = 5;
        System.out.println("x before post-increment: " + x);
        // x++ returns x THEN increments
        int result = x++;
        System.out.println("result = x++: " + result);
        System.out.println("x after post-increment:  " + x);
    }
}

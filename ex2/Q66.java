public class Q66 {
    public static void main(String[] args) {
        int x = 10;
        System.out.println("x before post-decrement: " + x);
        // x-- returns x THEN decrements
        int result = x--;
        System.out.println("result = x--: " + result);
        System.out.println("x after post-decrement:  " + x);
    }
}

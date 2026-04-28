public class Q65 {
    public static void main(String[] args) {
        int x = 5;
        // post-increment: uses value THEN increments
        System.out.println("Post-increment (x++): " + x++);
        System.out.println("x after post: " + x);
        x = 5; // reset
        // pre-increment: increments THEN uses value
        System.out.println("Pre-increment (++x):  " + ++x);
        System.out.println("x after pre:  " + x);
    }
}

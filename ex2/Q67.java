public class Q67 {
    public static void main(String[] args) {
        int x = 10;
        System.out.println("x before pre-decrement: " + x);
        // --x decrements THEN returns value
        int result = --x;
        System.out.println("result = --x: " + result);
        System.out.println("x after pre-decrement:  " + x);
    }
}

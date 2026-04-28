public class Q70 {
    public static void main(String[] args) {
        int x = 5;
        System.out.println("x = " + x);
        System.out.println("-x = " + (-x));       // unary minus
        System.out.println("+x = " + (+x));       // unary plus
        System.out.println("++x = " + (++x));     // pre-increment (x is now 6)
        System.out.println("x-- = " + (x--));     // post-decrement (x is now 5)
        System.out.println("!true = " + (!true)); // logical NOT
        System.out.println("Final x = " + x);
    }
}

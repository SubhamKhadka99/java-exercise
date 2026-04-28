public class Q23 {
    public static void main(String[] args) {
        double num = 256;
        System.out.println("Start: " + num);
        for (int i = 0; i < 4; i++) {
            num /= 2;
            System.out.println("After /= 2: " + num);
        }
    }
}

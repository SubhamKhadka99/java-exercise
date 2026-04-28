public class Q18 {
    public static void main(String[] args) {
        // Math.random() returns a value in [0.0, 1.0)
        double rand = Math.random();
        System.out.println("Random number: " + rand);
        // Random integer between 1 and 100:
        int randInt = (int)(Math.random() * 100) + 1;
        System.out.println("Random int (1-100): " + randInt);
    }
}

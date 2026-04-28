public class Q45 {
    public static void main(String[] args) {
        String s = "programming in java and java is great";
        char target = 'a';
        System.out.println("String: " + s);
        System.out.println("First occurrence of '" + target + "': " + s.indexOf(target));
        System.out.println("Last  occurrence of '" + target + "': " + s.lastIndexOf(target));
    }
}

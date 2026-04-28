public class Q43 {
    public static void main(String[] args) {
        String sentence = "Java is fun to learn";
        String[] words = sentence.split(" ");
        System.out.println("Words in sentence:");
        for (String w : words)
            System.out.println("  " + w);
    }
}

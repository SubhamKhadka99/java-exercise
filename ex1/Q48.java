public class Q48 {
    public static void main(String[] args) {
        String sentence = "Java is a great programming language";
        String[] words = sentence.split(" ");
        int wordCount = words.length;
        int charCount = sentence.replace(" ", "").length();
        System.out.println("Number of words:      " + wordCount);
        System.out.println("Characters (no spaces): " + charCount);
    }
}

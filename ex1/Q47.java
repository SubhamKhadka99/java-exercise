public class Q47 {
    public static void main(String[] args) {
        String sentence = "The quick brown fox jumps over the lazy dog";
        String[] words = sentence.split(" ");
        String longest = words[0];
        for (String w : words)
            if (w.length() > longest.length()) longest = w;
        System.out.println("Longest word: " + longest);
    }
}

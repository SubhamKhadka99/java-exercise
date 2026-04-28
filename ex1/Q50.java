public class Q50 {
    public static void main(String[] args) {
        String sentence = "the quick brown fox";
        String[] words = sentence.split(" ");
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            sb.append(Character.toUpperCase(w.charAt(0)))
              .append(w.substring(1))
              .append(" ");
        }
        System.out.println("Capitalized: " + sb.toString().trim());
    }
}

public class StringBuilderPractice_2026_12_24 {

    /**
     * Task 1: Return a new String with all vowels (a, e, i, o, u — both upper and lower case) removed.
     * Use StringBuilder (NOT s = s + ch).
     * Example: "Hello World" -> "Hll Wrld"
     */
    public static String removeVowels(String s) {
        StringBuilder sb = new StringBuilder(s);
        for (int i = 0; i < sb.length(); i++) {
            char ch = sb.charAt(i);
            if ("aeiouAEIOU".indexOf(ch) != -1) {
                sb.deleteCharAt(i);
                i--; // Adjust index after deletion
            }
        }
        return sb.toString();
    }

    /**
     * Task 2: Return true if s reads the same forwards and backwards (case-insensitive),
     * ignoring spaces. Use StringBuilder!
     * Example: "Race car" -> true, "Java" -> false
     */
    public static boolean isPalindromeIgnoreSpaces(String s) {
        StringBuilder sb = new StringBuilder(s.toLowerCase().replace(" ", ""));
        String cleaned = sb.toString();
        return cleaned.equals(new StringBuilder(cleaned).reverse().toString());
    }

    public static void main(String[] args) {
        System.out.println("--- Task 1: removeVowels ---");
        System.out.println("Hello World -> " + removeVowels("Hello World"));     // Expected: Hll Wrld
        System.out.println("AEIOUaeiou  -> " + removeVowels("AEIOUaeiou"));      // Expected: (empty)
        System.out.println("Java 26     -> " + removeVowels("Java 26"));         // Expected: Jv 26

        System.out.println("\n--- Task 2: isPalindromeIgnoreSpaces ---");
        System.out.println("Race car    -> " + isPalindromeIgnoreSpaces("Race car")); // Expected: true
        System.out.println("nurses run  -> " + isPalindromeIgnoreSpaces("nurses run")); // Expected: true
        System.out.println("Java        -> " + isPalindromeIgnoreSpaces("Java"));     // Expected: false
    }
}

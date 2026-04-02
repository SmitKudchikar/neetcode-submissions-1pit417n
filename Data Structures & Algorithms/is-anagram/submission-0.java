public class Solution {

    // Static method so it can be called without creating an object
    public static boolean isAnagram(String s, String t) {

        // Step 1: Length check
        if (s.length() != t.length()) {
            return false;
        }

        // Step 2: Track used characters in t
        boolean[] used = new boolean[t.length()];

        // Step 3: Match each character of s with t
        for (int i = 0; i < s.length(); i++) {
            boolean found = false;

            for (int j = 0; j < t.length(); j++) {
                if (!used[j] && s.charAt(i) == t.charAt(j)) {
                    used[j] = true;   // mark character as used
                    found = true;
                    break;
                }
            }

            if (!found) {
                return false;
            }
        }

        return true;
    }

    // Main method
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in); // fully qualified Scanner

        String s = sc.next();
        String t = sc.next();

        // Call static method directly without creating an object
        boolean result = isAnagram(s, t);

        System.out.println(result);
    }
}

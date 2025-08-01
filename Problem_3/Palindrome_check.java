public class Palindrome_check {

    public static boolean is_palindrome(String s) {
        // Clean the string (keep only letters and digits, convert to lowercase)
        StringBuilder cleaned = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                cleaned.append(Character.toLowerCase(c));
            }
        }

       
        System.out.println("Cleaned String: " + cleaned);

        // Two-pointer approach
        int left = 0;
        int right = cleaned.length() - 1;

        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false; // mismatch found
            }
            left++;
            right--;
        }
        return true; // if no mismatch, it's palindrome
    }

    public static void main(String[] args) {
        // Test Case 1
        String s1 = "A man, a plan, a canal: Panama";
        System.out.println("Output for Test Case 1: " + is_palindrome(s1));  // Expected: true

        // Test Case 2
        String s2 = "race a car";
        System.out.println("Output for Test Case 2: " + is_palindrome(s2));  // Expected: false

        // Test Case 3
        String s3 = " ";
        System.out.println("Output for Test Case 3: " + is_palindrome(s3));  // Expected: true
    }
}

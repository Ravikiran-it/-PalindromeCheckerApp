/**
 * UC2: Hardcoded Palindrome Validation
 * Goal: Check if a predefined string is a palindrome using basic loops.
 */
public class PalindromeCheckerApp {

    public static void main(String[] args) {
        // UC1: Welcome Message
        System.out.println("=================================");
        System.out.println("     PALINDROME CHECKER APP      ");
        System.out.println("           Version 2.0           ");
        System.out.println("=================================");

        // UC2: Hardcoded Palindrome Logic
        String input = "madam"; // Hardcoded string literal
        boolean isPalindrome = true;
        int length = input.length();

        // Hint: Loop only till half of the string length
        for (int i = 0; i < length / 2; i++) {
            if (input.charAt(i) != input.charAt(length - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }

        // Conditional Statement to display the result
        if (isPalindrome) {
            System.out.println("The string \"" + input + "\" is a Palindrome.");
        } else {
            System.out.println("The string \"" + input + "\" is NOT a Palindrome.");
        }
    }
}
/**
 * UC3: Palindrome Check Using String Reverse
 * Goal: Validate palindrome by comparing the original string with its reversed version.
 */
public class PalindromeCheckerApp {

    public static void main(String[] args) {
        // UC1: Welcome Message
        System.out.println("=================================");
        System.out.println("     PALINDROME CHECKER APP      ");
        System.out.println("           Version 3.0           ");
        System.out.println("=================================");

        // UC3: String Reverse Logic
        String input = "radar";
        String reversed = ""; // Initializing an empty string for reversal

        // Hint: Reverse string using a loop
        // Iterating from the last index down to 0
        for (int i = input.length() - 1; i >= 0; i--) {
            reversed += input.charAt(i); // String concatenation (Immutability concept)
        }

        // Compare original and reversed using .equals() for content validation
        if (input.equals(reversed)) {
            System.out.println("Original: " + input);
            System.out.println("Reversed: " + reversed);
            System.out.println("Result: The string is a Palindrome.");
        } else {
            System.out.println("Original: " + input);
            System.out.println("Reversed: " + reversed);
            System.out.println("Result: The string is NOT a Palindrome.");
        }
    }
}
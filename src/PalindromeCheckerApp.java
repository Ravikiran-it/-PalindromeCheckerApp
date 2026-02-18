import java.util.Scanner;
public class PalindromeCheckerApp {
        public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);

            System.out.println("📘 PALINDROME CHECKER APP - UC3");
            System.out.println("--------------------------------");
            System.out.print("Enter a string to check: ");

            String original = scanner.nextLine();
            String reversed = "";

            // Reverse string using for loop
            for (int i = original.length() - 1; i >= 0; i--) {
                reversed = reversed + original.charAt(i);
            }

            // Compare original and reversed using equals()
            if (original.equals(reversed)) {
                System.out.println("✅ The given string is a Palindrome.");
            } else {
                System.out.println("❌ The given string is NOT a Palindrome.");
            }

            scanner.close();
        }
    }



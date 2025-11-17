void main() {
    Scanner scanner = new Scanner(System.in);

    IO.println("=== Palindrome Checker Program ===");
    IO.print("Enter a word or phrase: ");
    String input = scanner.nextLine();


    String cleanInput = input.replaceAll("\\s+", "").toLowerCase();

    boolean isPalindrome = true;
    int length = cleanInput.length();


    for (int i = 0; i < length / 2; i++) {
        char leftChar = cleanInput.charAt(i);
        char rightChar = cleanInput.charAt(length - 1 - i);

        if (leftChar != rightChar) {
            isPalindrome = false;
            break;
        }
    }


    IO.println("\n--- Result ---");
    if (isPalindrome) {
        IO.println("\"" + input + "\" IS a palindrome! ✓");
    } else {
        IO.println("\"" + input + "\" is NOT a palindrome. ✗");
    }

    scanner.close();
}
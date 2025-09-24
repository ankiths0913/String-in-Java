//Write a program to count the occurrences of each character in a String.
public class CharacterCount {
    public static void main(String[] args) {
        String str = "Apple";

        // Outer loop for each character
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);

            // Check if this character has appeared before (avoid duplicates)
            boolean alreadyCounted = false;
            for (int k = 0; k < i; k++) {
                if (str.charAt(k) == c) {
                    alreadyCounted = true;
                    break;
                }
            }

            if (alreadyCounted) {
                continue; // skip this character
            }

            // Count occurrences of c
            int count = 0;
            for (int j = 0; j < str.length(); j++) {
                if (c == str.charAt(j)) {
                    count++;
                }
            }

            // Print only once
            System.out.println("Character " + c + ": " + count);
        }
    }
}

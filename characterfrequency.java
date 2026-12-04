public class characterfrequency {


    public static void main(String[] args) {
        String testString = "SmartWinnr Interview";
        
        // 1. Create a fixed array of size 26 for letters 'a' through 'z'
        int[] frequency = new int[26];

        // 2. Loop through the string length without any external methods
        for (int i = 0; i < testString.length(); i++) {
            char ch = testString.charAt(i);

            // Skip space characters manually
            if (ch == ' ') {
                continue;
            }

            // Convert Uppercase to Lowercase manually using ASCII values
            if (ch >= 'A' && ch <= 'Z') {
                ch = (char) (ch + 32); // 'A' (65) + 32 = 'a' (97)
            }

            // Map character to an array index (0 to 25) and increment the count
            if (ch >= 'a' && ch <= 'z') {
                int index = ch - 'a'; // e.g., 'c' (99) - 'a' (97) = index 2
                frequency[index]++;
            }
        }

        // 3. Print the formatted output array manually 
        System.out.print("{ ");
        boolean first = true;
        
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                if (!first) {
                    System.out.print(", ");
                }
                char character = (char) (i + 'a'); // Revert index back to character
                System.out.print(character + ": " + frequency[i]);
                first = false;
            }
        }
        System.out.println(" }");
    }
}

    


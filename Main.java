

    import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Test Input Data
        int[] nums = {2, 7, 11, 15};
        int target = 9;

        // Variables to hold our final answer indices
        int firstIndex = -1;
        int secondIndex = -1;

        // 1. Double loop (Brute force optimization) to check all pairs entirely from scratch
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                
                // Check if the current pair adds up to the target
                if (nums[i] + nums[j] == target) {
                    firstIndex = i;
                    secondIndex = j;
                    break; // Break the inner loop once found
                }
            }
            // If we found a valid pair, break the outer loop too
            if (firstIndex != -1) {
                break;
            }
        }

        // 2. Output the result manually without returning an array object
        if (firstIndex != -1) {
            System.out.println("Target " + target + " found at indices: [" + firstIndex + ", " + secondIndex + "]");
        } else {
            System.out.println("No matching pair found for target " + target);
        }
    }
}

    
